package dao;

import db.ConexaoDB;
import model.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO responsável pelas operações de persistência da entidade Produto.
 */
public class ProdutoDAO {

    public void inserir(Produto p) throws SQLException {
        String sql = "INSERT INTO produtos (nome, preco, quantidade_estoque, categoria) VALUES (?,?,?,?)";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNome());
            ps.setDouble(2, p.getPreco());
            ps.setInt   (3, p.getQuantidadeEstoque());
            ps.setString(4, p.getCategoria());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setId(rs.getInt(1));
            }
        }
    }

    public List<Produto> listarTodos() throws SQLException {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT id, nome, preco, quantidade_estoque, categoria FROM produtos ORDER BY nome";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(extrairProduto(rs));
        }
        return lista;
    }

    public Optional<Produto> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, preco, quantidade_estoque, categoria FROM produtos WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(extrairProduto(rs));
            }
        }
        return Optional.empty();
    }

    public List<Produto> listarPorCategoria(String categoria) throws SQLException {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT id, nome, preco, quantidade_estoque, categoria FROM produtos WHERE categoria=? ORDER BY nome";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, categoria);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(extrairProduto(rs));
            }
        }
        return lista;
    }

    public void atualizar(Produto p) throws SQLException {
        String sql = "UPDATE produtos SET nome=?, preco=?, quantidade_estoque=?, categoria=? WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNome());
            ps.setDouble(2, p.getPreco());
            ps.setInt   (3, p.getQuantidadeEstoque());
            ps.setString(4, p.getCategoria());
            ps.setInt   (5, p.getId());
            ps.executeUpdate();
        }
    }

    /** Atualiza apenas o estoque — usado após uma venda ser persistida. */
    public void atualizarEstoque(int id, int novoEstoque) throws SQLException {
        String sql = "UPDATE produtos SET quantidade_estoque=? WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, novoEstoque);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM produtos WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Produto extrairProduto(ResultSet rs) throws SQLException {
        return new Produto(
            rs.getInt   ("id"),
            rs.getString("nome"),
            rs.getDouble("preco"),
            rs.getInt   ("quantidade_estoque"),
            rs.getString("categoria")
        );
    }
}
