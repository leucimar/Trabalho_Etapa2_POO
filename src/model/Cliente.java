package model;

import java.time.LocalDate;

/**
 * Representa um Cliente da padaria.
 * Herda os atributos comuns de Pessoa.
 *
 * Conceito POO aplicado: Herança
 */
public class Cliente extends Pessoa {

    private String    endereco;
    private LocalDate dataCadastro;

    /** Construtor para novo cliente. */
    public Cliente(String nome, String cpf, String telefone, String endereco) {
        super(nome, cpf, telefone);
        this.endereco     = endereco;
        this.dataCadastro = LocalDate.now();
    }

    /** Construtor completo — usado pelo DAO ao reconstruir do banco. */
    public Cliente(int id, String nome, String cpf, String telefone,
                   String endereco, LocalDate dataCadastro) {
        super(id, nome, cpf, telefone);
        this.endereco     = endereco;
        this.dataCadastro = dataCadastro;
    }

    public String    getEndereco()    { return endereco; }
    public LocalDate getDataCadastro(){ return dataCadastro; }
    public void setEndereco(String e) { this.endereco = e; }

    @Override
    public String toString() {
        return "[CLIENTE] " + super.toString()
            + String.format(" | Endereço: %s | Cadastro: %s", endereco, dataCadastro);
    }
}
