package model;

/**
 * Representa um Fornecedor da padaria.
 * Não herda de Pessoa pois é uma empresa (tem CNPJ, não CPF).
 *
 * Conceito POO aplicado: Encapsulamento
 */
public class Fornecedor {

    private int    id;
    private String nomeEmpresa;
    private String cnpj;
    private String telefone;
    private String tipoProduto;

    /** Construtor para novo fornecedor. */
    public Fornecedor(String nomeEmpresa, String cnpj, String telefone, String tipoProduto) {
        if (cnpj == null || cnpj.trim().isEmpty()) {
            throw new IllegalArgumentException("CNPJ não pode ser vazio.");
        }
        this.nomeEmpresa = nomeEmpresa;
        this.cnpj        = cnpj;
        this.telefone    = telefone;
        this.tipoProduto = tipoProduto;
    }

    /** Construtor completo — usado pelo DAO ao reconstruir do banco. */
    public Fornecedor(int id, String nomeEmpresa, String cnpj,
                      String telefone, String tipoProduto) {
        this(nomeEmpresa, cnpj, telefone, tipoProduto);
        this.id = id;
    }

    public int    getId()           { return id; }
    public String getNomeEmpresa()  { return nomeEmpresa; }
    public String getCnpj()         { return cnpj; }
    public String getTelefone()     { return telefone; }
    public String getTipoProduto()  { return tipoProduto; }

    public void setId(int id)                   { this.id = id; }
    public void setTelefone(String telefone)    { this.telefone = telefone; }
    public void setTipoProduto(String tipo)     { this.tipoProduto = tipo; }
    public void setNomeEmpresa(String nome)     { this.nomeEmpresa = nome; }

    @Override
    public String toString() {
        return String.format("[FORNECEDOR] %s | CNPJ: %s | Telefone: %s | Tipo: %s",
            nomeEmpresa, cnpj, telefone, tipoProduto);
    }
}
