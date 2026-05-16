package model;

import java.time.LocalDate;

/**
 * Representa um Funcionário da padaria.
 * Herda os atributos comuns de Pessoa.
 *
 * Conceito POO aplicado: Herança
 */
public class Funcionario extends Pessoa {

    private String    cargo;
    private double    salario;
    private LocalDate dataContratacao;

    /** Construtor para novo funcionário. */
    public Funcionario(String nome, String cpf, String telefone, String cargo, double salario) {
        super(nome, cpf, telefone);
        if (salario < 0) throw new IllegalArgumentException("Salário não pode ser negativo.");
        this.cargo           = cargo;
        this.salario         = salario;
        this.dataContratacao = LocalDate.now();
    }

    /** Construtor completo — usado pelo DAO ao reconstruir do banco. */
    public Funcionario(int id, String nome, String cpf, String telefone,
                       String cargo, double salario, LocalDate dataContratacao) {
        super(id, nome, cpf, telefone);
        this.cargo           = cargo;
        this.salario         = salario;
        this.dataContratacao = dataContratacao;
    }

    public String    getCargo()            { return cargo; }
    public double    getSalario()          { return salario; }
    public LocalDate getDataContratacao()  { return dataContratacao; }

    public void setCargo(String cargo) { this.cargo = cargo; }

    /** Salário só pode ser alterado por método controlado — nunca direto. */
    public void reajustarSalario(double novoSalario) {
        if (novoSalario < 0) throw new IllegalArgumentException("Salário não pode ser negativo.");
        this.salario = novoSalario;
    }

    @Override
    public String toString() {
        return "[FUNCIONÁRIO] " + super.toString()
            + String.format(" | Cargo: %s | Salário: R$ %.2f | Contratação: %s",
                cargo, salario, dataContratacao);
    }
}
