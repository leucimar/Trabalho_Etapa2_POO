package dao;

import db.ConexaoDB;
import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO responsável pelas operações de persistência das entidades Venda e ItemVenda.
 *
 * A persistência de uma venda envolve três tabelas:
 *  - vendas          (cabeçalho)
 *  - itens_venda     (linhas)
 *  - produtos        (estoque atualizado via ProdutoDAO)
 *
 * Toda a operação de inserção ocorre dentro de uma única transação,
 * garantindo consistência: ou tudo é salvo, ou nada é.
 */
public class VendaDAO {

    private final ProdutoDAO    produtoDAO    = new ProdutoDAO();
    private final ClienteDAO    clienteDAO    = new ClienteDAO();
    private final FuncionarioDAO funcionarioDAO = new FuncionarioDAO();

    // --------------------------------------------------------
    // CREATE — inserção transacional de venda + itens + estoque
    // --------------------------------------------------------
    public void inserir(Venda venda) throws SQLException {
        Connection con = ConexaoDB.getConexao();
        con.setAutoCommit(false);

        try {
            // 1. Insere o cabeçalho da venda
            String sqlVenda = """
                INSERT INTO vendas (data_venda, id_cliente, id_funcionario, status_pagamento,
                                    forma_pagamento, total)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

            try (PreparedStatement ps = con.prepareStatement(sqlVenda, Statement.RETURN_GENERATED_KEYS)) {
                ps.setTimestamp(1, Timestamp.valueOf(venda.getDataVenda()));
                if (venda.getCliente() != null) {
                    ps.setInt(2, venda.getCliente().getId());
                } else {
                    ps.setNull(2, Types.INTEGER);
                }
                ps.setInt   (3, venda.getFuncionario().getId());
                ps.setString(4, venda.getStatusPagamento());
                ps.setString(5, venda.getFormaPagamento() != null
                                ? venda.getFormaPagamento().getDescricao() : "N/A");
                ps.setDouble(6, venda.calcularTotal());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) venda.setId(rs.getInt(1));
                }
            }

            // 2. Insere cada item e atualiza o estoque no banco
            String sqlItem = "INSERT INTO itens_venda (id_venda, id_produto, quantidade, subtotal) VALUES (?,?,?,?)";
            try (PreparedStatement psItem = con.prepareStatement(sqlItem, Statement.RETURN_GENERATED_KEYS)) {
                for (ItemVenda item : venda.getItens()) {
                    psItem.setInt   (1, venda.getId());
                    psItem.setInt   (2, item.getProduto().getId());
                    psItem.setInt   (3, item.getQuantidade());
                    psItem.setDouble(4, item.getSubtotal());
                    psItem.addBatch();
                }
                psItem.executeBatch();
            }

            // 3. Atualiza o estoque de cada produto no banco
            String sqlEstoque = "UPDATE produtos SET quantidade_estoque=? WHERE id=?";
            try (PreparedStatement psEst = con.prepareStatement(sqlEstoque)) {
                for (ItemVenda item : venda.getItens()) {
                    psEst.setInt(1, item.getProduto().getQuantidadeEstoque());
                    psEst.setInt(2, item.getProduto().getId());
                    psEst.addBatch();
                }
                psEst.executeBatch();
            }

            con.commit();

        } catch (SQLException e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
        }
    }

    // --------------------------------------------------------
    // READ — listar todas as vendas (cabeçalho + itens)
    // --------------------------------------------------------
    public List<Venda> listarTodas() throws SQLException {
        List<Venda> lista = new ArrayList<>();
        String sql = """
            SELECT id, data_venda, id_cliente, id_funcionario, status_pagamento
            FROM vendas ORDER BY data_venda DESC
            """;
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(reconstruirVenda(rs));
            }
        }
        return lista;
    }

    // --------------------------------------------------------
    // READ — buscar venda por ID (com todos os itens)
    // --------------------------------------------------------
    public Optional<Venda> buscarPorId(int id) throws SQLException {
        String sql = """
            SELECT id, data_venda, id_cliente, id_funcionario, status_pagamento
            FROM vendas WHERE id=?
            """;
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Venda venda = reconstruirVenda(rs);
                    carregarItens(venda);
                    return Optional.of(venda);
                }
            }
        }
        return Optional.empty();
    }

    // --------------------------------------------------------
    // READ — vendas por funcionário
    // --------------------------------------------------------
    public List<Venda> listarPorFuncionario(int idFuncionario) throws SQLException {
        List<Venda> lista = new ArrayList<>();
        String sql = """
            SELECT id, data_venda, id_cliente, id_funcionario, status_pagamento
            FROM vendas WHERE id_funcionario=? ORDER BY data_venda DESC
            """;
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idFuncionario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(reconstruirVenda(rs));
            }
        }
        return lista;
    }

    // --------------------------------------------------------
    // Helpers privados
    // --------------------------------------------------------
    private Venda reconstruirVenda(ResultSet rs) throws SQLException {
        int idCliente = rs.getInt("id_cliente");
        Cliente cliente = null;
        if (!rs.wasNull()) {
            cliente = clienteDAO.buscarPorId(idCliente).orElse(null);
        }

        Funcionario funcionario = funcionarioDAO
            .buscarPorId(rs.getInt("id_funcionario"))
            .orElseThrow(() -> new SQLException("Funcionário não encontrado."));

        Venda venda = new Venda(
            rs.getInt      ("id"),
            rs.getTimestamp("data_venda").toLocalDateTime(),
            cliente,
            funcionario,
            rs.getString   ("status_pagamento")
        );

        carregarItens(venda);
        return venda;
    }

    private void carregarItens(Venda venda) throws SQLException {
        String sql = """
            SELECT iv.id, iv.id_produto, iv.quantidade
            FROM itens_venda iv WHERE iv.id_venda=?
            """;
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, venda.getId());
            try (ResultSet rs = ps.executeQuery()) {
                List<ItemVenda> itens = new ArrayList<>();
                while (rs.next()) {
                    Produto produto = produtoDAO.buscarPorId(rs.getInt("id_produto"))
                        .orElseThrow(() -> new SQLException("Produto não encontrado."));
                    itens.add(new ItemVenda(rs.getInt("id"), produto, rs.getInt("quantidade")));
                }
                venda.setItens(itens);
            }
        }
    }
}
