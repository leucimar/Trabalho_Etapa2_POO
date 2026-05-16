package model;

/**
 * Representa um item dentro de uma venda (produto + quantidade).
 * Encapsula a relação entre produto e quantidade comprada.
 */
public class ItemVenda {

    private int     id;
    private Produto produto;
    private int     quantidade;

    public ItemVenda(Produto produto, int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva.");
        this.produto    = produto;
        this.quantidade = quantidade;
    }

    public ItemVenda(int id, Produto produto, int quantidade) {
        this(produto, quantidade);
        this.id = id;
    }

    public int     getId()        { return id; }
    public Produto getProduto()   { return produto; }
    public int     getQuantidade(){ return quantidade; }
    public void    setId(int id)  { this.id = id; }

    /** Calcula o subtotal deste item (preço × quantidade). */
    public double getSubtotal() {
        return produto.getPreco() * quantidade;
    }

    @Override
    public String toString() {
        return String.format("  - %s x%d = R$ %.2f",
            produto.getNome(), quantidade, getSubtotal());
    }
}
