package model;

/**
 * Representa um Produto vendido pela padaria.
 *
 * Conceito POO aplicado: Encapsulamento — preço e estoque nunca ficam negativos.
 */
public class Produto {

    private int    id;
    private String nome;
    private double preco;
    private int    quantidadeEstoque;
    private String categoria;

    /** Construtor para novo produto (id será gerado pelo banco). */
    public Produto(String nome, double preco, int quantidadeEstoque, String categoria) {
        if (preco < 0)             throw new IllegalArgumentException("Preço não pode ser negativo.");
        if (quantidadeEstoque < 0) throw new IllegalArgumentException("Estoque não pode ser negativo.");
        this.nome              = nome;
        this.preco             = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.categoria         = categoria;
    }

    /** Construtor completo — usado pelo DAO ao reconstruir do banco. */
    public Produto(int id, String nome, double preco, int quantidadeEstoque, String categoria) {
        this(nome, preco, quantidadeEstoque, categoria);
        this.id = id;
    }

    public int    getId()                  { return id; }
    public String getNome()                { return nome; }
    public double getPreco()               { return preco; }
    public int    getQuantidadeEstoque()   { return quantidadeEstoque; }
    public String getCategoria()           { return categoria; }

    public void setId(int id)            { this.id = id; }
    public void setNome(String nome)     { this.nome = nome; }
    public void setCategoria(String cat) { this.categoria = cat; }

    public void setPreco(double preco) {
        if (preco < 0) throw new IllegalArgumentException("Preço não pode ser negativo.");
        this.preco = preco;
    }

    /**
     * Reduz o estoque após uma venda.
     * Lança exceção se a quantidade solicitada for maior que o disponível.
     */
    public void reduzirEstoque(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva.");
        if (quantidade > quantidadeEstoque) {
            throw new IllegalStateException(
                "Estoque insuficiente para \"" + nome + "\". Disponível: " + quantidadeEstoque);
        }
        this.quantidadeEstoque -= quantidade;
    }

    /** Repõe estoque (entrada de mercadoria). */
    public void adicionarEstoque(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva.");
        this.quantidadeEstoque += quantidade;
    }

    @Override
    public String toString() {
        return String.format("[PRODUTO #%d] %s | Preço: R$ %.2f | Estoque: %d | Categoria: %s",
            id, nome, preco, quantidadeEstoque, categoria);
    }
}
