package dao;

import db.ConexaoDB;
import model.Cliente;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO responsável pelas operações de persistência da entidade Cliente.
 */
public class ClienteDAO {

    // --------------------------------------------------------
    // CREATE
    // --------------------------------------------------------
    public void inserir(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (nome, cpf, telefone, endereco, data_cadastro) VALUES (?,?,?,?,?)";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getCpf());
            ps.setString(3, cliente.getTelefone());
            ps.setString(4, cliente.getEndereco());
            ps.setDate  (5, Date.valueOf(cliente.getDataCadastro()));
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) cliente.setId(rs.getInt(1));
            }
        }
    }

    // --------------------------------------------------------
    // READ — todos
    // --------------------------------------------------------
    public List<Cliente> listarTodos() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id, nome, cpf, telefone, endereco, data_cadastro FROM clientes ORDER BY nome";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(extrairCliente(rs));
            }
        }
        return lista;
    }

    // --------------------------------------------------------
    // READ — por ID
    // --------------------------------------------------------
    public Optional<Cliente> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, cpf, telefone, endereco, data_cadastro FROM clientes WHERE id = ?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(extrairCliente(rs));
            }
        }
        return Optional.empty();
    }

    // --------------------------------------------------------
    // READ — por CPF
    // --------------------------------------------------------
    public Optional<Cliente> buscarPorCpf(String cpf) throws SQLException {
        String sql = "SELECT id, nome, cpf, telefone, endereco, data_cadastro FROM clientes WHERE cpf = ?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cpf);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(extrairCliente(rs));
            }
        }
        return Optional.empty();
    }

    // --------------------------------------------------------
    // UPDATE
    // --------------------------------------------------------
    public void atualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE clientes SET nome=?, telefone=?, endereco=? WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getTelefone());
            ps.setString(3, cliente.getEndereco());
            ps.setInt   (4, cliente.getId());
            ps.executeUpdate();
        }
    }

    // --------------------------------------------------------
    // DELETE
    // --------------------------------------------------------
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // --------------------------------------------------------
    // Helper
    // --------------------------------------------------------
    private Cliente extrairCliente(ResultSet rs) throws SQLException {
        return new Cliente(
            rs.getInt   ("id"),
            rs.getString("nome"),
            rs.getString("cpf"),
            rs.getString("telefone"),
            rs.getString("endereco"),
            rs.getDate  ("data_cadastro").toLocalDate()
        );
    }
}
