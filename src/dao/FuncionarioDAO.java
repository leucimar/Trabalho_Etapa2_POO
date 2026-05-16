package dao;

import db.ConexaoDB;
import model.Funcionario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO responsável pelas operações de persistência da entidade Funcionario.
 */
public class FuncionarioDAO {

    public void inserir(Funcionario f) throws SQLException {
        String sql = "INSERT INTO funcionarios (nome, cpf, telefone, cargo, salario, data_contratacao) VALUES (?,?,?,?,?,?)";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, f.getNome());
            ps.setString(2, f.getCpf());
            ps.setString(3, f.getTelefone());
            ps.setString(4, f.getCargo());
            ps.setDouble(5, f.getSalario());
            ps.setDate  (6, Date.valueOf(f.getDataContratacao()));
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) f.setId(rs.getInt(1));
            }
        }
    }

    public List<Funcionario> listarTodos() throws SQLException {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT id, nome, cpf, telefone, cargo, salario, data_contratacao FROM funcionarios ORDER BY nome";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(extrairFuncionario(rs));
        }
        return lista;
    }

    public Optional<Funcionario> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, cpf, telefone, cargo, salario, data_contratacao FROM funcionarios WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(extrairFuncionario(rs));
            }
        }
        return Optional.empty();
    }

    public Optional<Funcionario> buscarPorCpf(String cpf) throws SQLException {
        String sql = "SELECT id, nome, cpf, telefone, cargo, salario, data_contratacao FROM funcionarios WHERE cpf=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cpf);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(extrairFuncionario(rs));
            }
        }
        return Optional.empty();
    }

    public void atualizar(Funcionario f) throws SQLException {
        String sql = "UPDATE funcionarios SET nome=?, telefone=?, cargo=?, salario=? WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, f.getNome());
            ps.setString(2, f.getTelefone());
            ps.setString(3, f.getCargo());
            ps.setDouble(4, f.getSalario());
            ps.setInt   (5, f.getId());
            ps.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM funcionarios WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Funcionario extrairFuncionario(ResultSet rs) throws SQLException {
        return new Funcionario(
            rs.getInt   ("id"),
            rs.getString("nome"),
            rs.getString("cpf"),
            rs.getString("telefone"),
            rs.getString("cargo"),
            rs.getDouble("salario"),
            rs.getDate  ("data_contratacao").toLocalDate()
        );
    }
}
