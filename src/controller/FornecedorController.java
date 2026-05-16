package controller;

import dao.FornecedorDAO;
import model.Fornecedor;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Controller responsável pelas regras de negócio relacionadas a Fornecedores.
 */
public class FornecedorController {

    private final FornecedorDAO dao = new FornecedorDAO();

    public void cadastrar(String nome, String cnpj, String telefone,
                          String tipoProduto) throws SQLException {
        Fornecedor f = new Fornecedor(nome, cnpj, telefone, tipoProduto);
        dao.inserir(f);
        System.out.println("Fornecedor cadastrado com sucesso! ID gerado: " + f.getId());
    }

    public List<Fornecedor> listarTodos() throws SQLException {
        return dao.listarTodos();
    }

    public Optional<Fornecedor> buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public void atualizar(int id, String nome, String telefone,
                          String tipoProduto) throws SQLException {
        Fornecedor f = dao.buscarPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("Fornecedor não encontrado: " + id));
        f.setNomeEmpresa(nome);
        f.setTelefone(telefone);
        f.setTipoProduto(tipoProduto);
        dao.atualizar(f);
        System.out.println("Fornecedor atualizado com sucesso.");
    }

    public void deletar(int id) throws SQLException {
        dao.deletar(id);
        System.out.println("Fornecedor removido com sucesso.");
    }
}
