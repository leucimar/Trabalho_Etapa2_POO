package controller;

import dao.ClienteDAO;
import model.Cliente;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Controller responsável pelas regras de negócio relacionadas a Clientes.
 * Intermediário entre a View e o DAO, sem lógica de apresentação.
 */
public class ClienteController {

    private final ClienteDAO dao = new ClienteDAO();

    public void cadastrar(String nome, String cpf, String telefone, String endereco) throws SQLException {
        // Regra: CPF já existente não pode ser recadastrado
        if (dao.buscarPorCpf(cpf).isPresent()) {
            throw new IllegalArgumentException("CPF já cadastrado: " + cpf);
        }
        Cliente cliente = new Cliente(nome, cpf, telefone, endereco);
        dao.inserir(cliente);
        System.out.println("Cliente cadastrado com sucesso! ID gerado: " + cliente.getId());
    }

    public List<Cliente> listarTodos() throws SQLException {
        return dao.listarTodos();
    }

    public Optional<Cliente> buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public Optional<Cliente> buscarPorCpf(String cpf) throws SQLException {
        return dao.buscarPorCpf(cpf);
    }

    public void atualizar(int id, String nome, String telefone, String endereco) throws SQLException {
        Cliente c = dao.buscarPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado com ID: " + id));
        c.setNome(nome);
        c.setTelefone(telefone);
        c.setEndereco(endereco);
        dao.atualizar(c);
        System.out.println("Cliente atualizado com sucesso.");
    }

    public void deletar(int id) throws SQLException {
        dao.deletar(id);
        System.out.println("Cliente removido com sucesso.");
    }
}
