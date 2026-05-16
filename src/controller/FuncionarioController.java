package controller;

import dao.FuncionarioDAO;
import model.Funcionario;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Controller responsável pelas regras de negócio relacionadas a Funcionários.
 */
public class FuncionarioController {

    private final FuncionarioDAO dao = new FuncionarioDAO();

    public void cadastrar(String nome, String cpf, String telefone,
                          String cargo, double salario) throws SQLException {
        if (dao.buscarPorCpf(cpf).isPresent()) {
            throw new IllegalArgumentException("CPF já cadastrado: " + cpf);
        }
        Funcionario f = new Funcionario(nome, cpf, telefone, cargo, salario);
        dao.inserir(f);
        System.out.println("Funcionário cadastrado com sucesso! ID gerado: " + f.getId());
    }

    public List<Funcionario> listarTodos() throws SQLException {
        return dao.listarTodos();
    }

    public Optional<Funcionario> buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public Optional<Funcionario> buscarPorCpf(String cpf) throws SQLException {
        return dao.buscarPorCpf(cpf);
    }

    public void reajustarSalario(int id, double novoSalario) throws SQLException {
        Funcionario f = dao.buscarPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("Funcionário não encontrado: " + id));
        f.reajustarSalario(novoSalario);
        dao.atualizar(f);
        System.out.printf("Salário reajustado para R$ %.2f%n", novoSalario);
    }

    public void atualizar(int id, String nome, String telefone, String cargo) throws SQLException {
        Funcionario f = dao.buscarPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("Funcionário não encontrado: " + id));
        f.setNome(nome);
        f.setTelefone(telefone);
        f.setCargo(cargo);
        dao.atualizar(f);
        System.out.println("Funcionário atualizado com sucesso.");
    }

    public void deletar(int id) throws SQLException {
        dao.deletar(id);
        System.out.println("Funcionário removido com sucesso.");
    }
}
