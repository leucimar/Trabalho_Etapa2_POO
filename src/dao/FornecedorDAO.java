package dao;

import db.ConexaoDB;
import model.Fornecedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO responsável pelas operações de persistência da entidade Fornecedor.
 */
public class FornecedorDAO {

    public void inserir(Fornecedor f) throws SQLException {
        String sql = "INSERT INTO fornecedores (nome_empresa, cnpj, telefone, tipo_produto) VALUES (?,?,?,?)";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, f.getNomeEmpresa());
            ps.setString(2, f.getCnpj());
            ps.setString(3, f.getTelefone());
            ps.setString(4, f.getTipoProduto());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) f.setId(rs.getInt(1));
            }
        }
    }

    public List<Fornecedor> listarTodos() throws SQLException {
        List<Fornecedor> lista = new ArrayList<>();
        String sql = "SELECT id, nome_empresa, cnpj, telefone, tipo_produto FROM fornecedores ORDER BY nome_empresa";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(extrairFornecedor(rs));
        }
        return lista;
    }

    public Optional<Fornecedor> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome_empresa, cnpj, telefone, tipo_produto FROM fornecedores WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(extrairFornecedor(rs));
            }
        }
        return Optional.empty();
    }

    public void atualizar(Fornecedor f) throws SQLException {
        String sql = "UPDATE fornecedores SET nome_empresa=?, telefone=?, tipo_produto=? WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, f.getNomeEmpresa());
            ps.setString(2, f.getTelefone());
            ps.setString(3, f.getTipoProduto());
            ps.setInt   (4, f.getId());
            ps.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM fornecedores WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Fornecedor extrairFornecedor(ResultSet rs) throws SQLException {
        return new Fornecedor(
            rs.getInt   ("id"),
            rs.getString("nome_empresa"),
            rs.getString("cnpj"),
            rs.getString("telefone"),
            rs.getString("tipo_produto")
        );
    }
}
