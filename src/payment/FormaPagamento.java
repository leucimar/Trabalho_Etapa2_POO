package payment;

/**
 * Interface que representa uma forma de pagamento.
 *
 * Conceito POO aplicado: Polimorfismo + Princípio Aberto/Fechado.
 * Novas formas de pagamento (ex: Pix) só precisam implementar esta interface.
 */
public interface FormaPagamento {
    void processarPagamento(double valor);
    String getDescricao();
}
