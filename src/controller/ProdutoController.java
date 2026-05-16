package controller;

import dao.ProdutoDAO;
import model.Produto;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Controller responsável pelas regras de negócio relacionadas a Produtos.
 */
public class ProdutoController {

    private final ProdutoDAO dao = new ProdutoDAO();

    public void cadastrar(String nome, double preco, int estoque,
                          String categoria) throws SQLException {
        Produto p = new Produto(nome, preco, estoque, categoria);
        dao.inserir(p);
        System.out.println("Produto cadastrado com sucesso! ID gerado: " + p.getId());
    }

    public List<Produto> listarTodos() throws SQLException {
        return dao.listarTodos();
    }

    public Optional<Produto> buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public List<Produto> listarPorCategoria(String categoria) throws SQLException {
        return dao.listarPorCategoria(categoria);
    }

    public void atualizarPreco(int id, double novoPreco) throws SQLException {
        Produto p = dao.buscarPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + id));
        p.setPreco(novoPreco);
        dao.atualizar(p);
        System.out.printf("Preço do produto '%s' atualizado para R$ %.2f%n", p.getNome(), novoPreco);
    }

    public void reporEstoque(int id, int quantidade) throws SQLException {
        Produto p = dao.buscarPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + id));
        p.adicionarEstoque(quantidade);
        dao.atualizar(p);
        System.out.printf("Estoque de '%s' reposto. Novo estoque: %d%n",
            p.getNome(), p.getQuantidadeEstoque());
    }

    public void deletar(int id) throws SQLException {
        dao.deletar(id);
        System.out.println("Produto removido com sucesso.");
    }
}
