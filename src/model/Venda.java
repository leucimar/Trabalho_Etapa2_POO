package model;

import payment.FormaPagamento;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma Venda realizada na padaria.
 *
 * Conceito POO aplicado:
 *  - Sobrecarga de construtores (duas formas de iniciar a venda)
 *  - Encapsulamento (total calculado automaticamente)
 *  - Composição (Venda contém Lista de ItemVenda)
 */
public class Venda {

    private int             id;
    private LocalDateTime   dataVenda;
    private Cliente         cliente;         // opcional
    private Funcionario     funcionario;     // obrigatório
    private List<ItemVenda> itens;
    private FormaPagamento  formaPagamento;
    private String          statusPagamento; // "PENDENTE" | "FINALIZADA"

    // --------------------------------------------------------
    // Construtor 1: venda simples (sem produtos de início)
    // --------------------------------------------------------
    public Venda(Cliente cliente, Funcionario funcionario) {
        if (funcionario == null) throw new IllegalArgumentException("Funcionário é obrigatório.");
        this.dataVenda      = LocalDateTime.now();
        this.cliente        = cliente;
        this.funcionario    = funcionario;
        this.itens          = new ArrayList<>();
        this.statusPagamento = "PENDENTE";
    }

    // --------------------------------------------------------
    // Construtor 2: venda já iniciada com lista de itens
    // --------------------------------------------------------
    public Venda(Cliente cliente, Funcionario funcionario, List<ItemVenda> itens) {
        this(cliente, funcionario);
        for (ItemVenda item : itens) {
            adicionarItem(item.getProduto(), item.getQuantidade());
        }
    }

    // --------------------------------------------------------
    // Construtor completo — usado pelo DAO ao reconstruir do banco
    // --------------------------------------------------------
    public Venda(int id, LocalDateTime dataVenda, Cliente cliente,
                 Funcionario funcionario, String statusPagamento) {
        if (funcionario == null) throw new IllegalArgumentException("Funcionário é obrigatório.");
        this.id             = id;
        this.dataVenda      = dataVenda;
        this.cliente        = cliente;
        this.funcionario    = funcionario;
        this.itens          = new ArrayList<>();
        this.statusPagamento = statusPagamento;
    }

    /** Adiciona um produto à venda e já desconta do estoque. */
    public void adicionarItem(Produto produto, int quantidade) {
        produto.reduzirEstoque(quantidade);
        itens.add(new ItemVenda(produto, quantidade));
    }

    /**
     * Calcula o total da venda somando todos os subtotais.
     * Sempre calculado dinamicamente — nunca armazenado como valor fixo.
     */
    public double calcularTotal() {
        double total = 0;
        for (ItemVenda item : itens) total += item.getSubtotal();
        return total;
    }

    public void setFormaPagamento(FormaPagamento fp)  { this.formaPagamento = fp; }
    public void setId(int id)                         { this.id = id; }
    public void setStatusPagamento(String status)     { this.statusPagamento = status; }
    public void setItens(List<ItemVenda> itens)       { this.itens = itens; }

    /** Finaliza a venda processando o pagamento — exibe o cupom no console. */
    public void finalizar() {
        if (formaPagamento == null) {
            throw new IllegalStateException("Informe uma forma de pagamento antes de finalizar.");
        }
        System.out.println("\n========================================");
        System.out.println("  CUPOM DE VENDA #" + id);
        System.out.println("========================================");
        System.out.println("  Data: " + dataVenda);
        System.out.println("  Funcionário: " + funcionario.getNome() + " (" + funcionario.getCargo() + ")");
        System.out.println("  Cliente: " + (cliente != null ? cliente.getNome() : "Consumidor Final"));
        System.out.println("  Itens:");
        for (ItemVenda item : itens) System.out.println(item);
        System.out.printf("  TOTAL: R$ %.2f%n", calcularTotal());
        System.out.println("  Pagamento: " + formaPagamento.getDescricao());
        formaPagamento.processarPagamento(calcularTotal());
        this.statusPagamento = "FINALIZADA";
        System.out.println("========================================\n");
    }

    // Getters
    public int             getId()              { return id; }
    public LocalDateTime   getDataVenda()       { return dataVenda; }
    public Cliente         getCliente()         { return cliente; }
    public Funcionario     getFuncionario()      { return funcionario; }
    public List<ItemVenda> getItens()           { return itens; }
    public FormaPagamento  getFormaPagamento()   { return formaPagamento; }
    public String          getStatusPagamento() { return statusPagamento; }
}
