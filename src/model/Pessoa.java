package model;

/**
 * Classe abstrata que representa uma Pessoa genérica.
 * Evita repetição de código entre Cliente e Funcionário,
 * centralizando os atributos comuns (nome, CPF, telefone).
 *
 * Conceito POO aplicado: Herança + Abstração
 */
public abstract class Pessoa {

    private int id;
    private String nome;
    private String cpf;
    private String telefone;

    /** Construtor usado ao criar uma nova pessoa (id ainda não existe no banco). */
    public Pessoa(String nome, String cpf, String telefone) {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("CPF não pode ser vazio.");
        }
        this.nome = nome;
        this.cpf  = cpf;
        this.telefone = telefone;
    }

    /** Construtor completo usado pelo DAO ao reconstruir o objeto a partir do banco. */
    public Pessoa(int id, String nome, String cpf, String telefone) {
        this(nome, cpf, telefone);
        this.id = id;
    }

    public int    getId()       { return id; }
    public String getNome()     { return nome; }
    public String getCpf()      { return cpf; }
    public String getTelefone() { return telefone; }

    public void setId(int id)              { this.id = id; }
    public void setTelefone(String tel)    { this.telefone = tel; }
    public void setNome(String nome)       { this.nome = nome; }

    @Override
    public String toString() {
        return String.format("Nome: %s | CPF: %s | Telefone: %s", nome, cpf, telefone);
    }
}
