package controller;

import dao.ClienteDAO;
import dao.FuncionarioDAO;
import dao.ProdutoDAO;
import dao.VendaDAO;
import model.*;
import payment.*;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Controller responsável pelas regras de negócio relacionadas a Vendas.
 *
 * Orquestra a criação de uma venda, adiciona itens,
 * processa o pagamento e persiste tudo de forma transacional.
 */
public class VendaController {

    private final VendaDAO      vendaDAO      = new VendaDAO();
    private final ClienteDAO    clienteDAO    = new ClienteDAO();
    private final FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
    private final ProdutoDAO    produtoDAO    = new ProdutoDAO();

    /**
     * Realiza uma venda completa com pagamento em dinheiro.
     *
     * @param idCliente     ID do cliente (null para consumidor final)
     * @param idFuncionario ID do funcionário que registra a venda
     * @param idsProdutos   lista de IDs de produtos
     * @param quantidades   quantidades correspondentes a cada produto
     * @param valorPago     valor entregue em dinheiro
     */
    public void realizarVendaDinheiro(Integer idCliente, int idFuncionario,
                                      List<Integer> idsProdutos, List<Integer> quantidades,
                                      double valorPago) throws SQLException {
        Venda venda = montarVenda(idCliente, idFuncionario, idsProdutos, quantidades);
        venda.setFormaPagamento(new PagamentoDinheiro(valorPago));
        venda.finalizar();
        vendaDAO.inserir(venda);
        System.out.println("Venda #" + venda.getId() + " persistida no banco com sucesso.");
    }

    /**
     * Realiza uma venda completa com pagamento em cartão de crédito.
     */
    public void realizarVendaCartao(Integer idCliente, int idFuncionario,
                                    List<Integer> idsProdutos, List<Integer> quantidades,
                                    String ultimos4, int parcelas) throws SQLException {
        Venda venda = montarVenda(idCliente, idFuncionario, idsProdutos, quantidades);
        venda.setFormaPagamento(new PagamentoCartaoCredito(ultimos4, parcelas));
        venda.finalizar();
        vendaDAO.inserir(venda);
        System.out.println("Venda #" + venda.getId() + " persistida no banco com sucesso.");
    }

    /**
     * Realiza uma venda completa com pagamento via Pix.
     */
    public void realizarVendaPix(Integer idCliente, int idFuncionario,
                                 List<Integer> idsProdutos, List<Integer> quantidades,
                                 String chavePix) throws SQLException {
        Venda venda = montarVenda(idCliente, idFuncionario, idsProdutos, quantidades);
        venda.setFormaPagamento(new PagamentoPix(chavePix));
        venda.finalizar();
        vendaDAO.inserir(venda);
        System.out.println("Venda #" + venda.getId() + " persistida no banco com sucesso.");
    }

    public List<Venda> listarTodas() throws SQLException {
        return vendaDAO.listarTodas();
    }

    public Optional<Venda> buscarPorId(int id) throws SQLException {
        return vendaDAO.buscarPorId(id);
    }

    public List<Venda> listarPorFuncionario(int idFuncionario) throws SQLException {
        return vendaDAO.listarPorFuncionario(idFuncionario);
    }

    // --------------------------------------------------------
    // Helper: monta o objeto Venda antes do pagamento
    // --------------------------------------------------------
    private Venda montarVenda(Integer idCliente, int idFuncionario,
                              List<Integer> idsProdutos, List<Integer> quantidades) throws SQLException {
        if (idsProdutos.size() != quantidades.size()) {
            throw new IllegalArgumentException("Listas de produtos e quantidades com tamanhos diferentes.");
        }

        Cliente cliente = null;
        if (idCliente != null) {
            cliente = clienteDAO.buscarPorId(idCliente)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado: " + idCliente));
        }

        Funcionario funcionario = funcionarioDAO.buscarPorId(idFuncionario)
            .orElseThrow(() -> new IllegalArgumentException("Funcionário não encontrado: " + idFuncionario));

        Venda venda = new Venda(cliente, funcionario);

        for (int i = 0; i < idsProdutos.size(); i++) {
            Produto produto = produtoDAO.buscarPorId(idsProdutos.get(i))
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado."));
            venda.adicionarItem(produto, quantidades.get(i));
        }

        return venda;
    }
}
