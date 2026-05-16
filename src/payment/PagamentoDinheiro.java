package payment;

public class PagamentoDinheiro implements FormaPagamento {

    private double valorRecebido;

    public PagamentoDinheiro(double valorRecebido) {
        this.valorRecebido = valorRecebido;
    }

    @Override
    public void processarPagamento(double valor) {
        double troco = valorRecebido - valor;
        System.out.printf("  Pagamento em DINHEIRO: R$ %.2f recebido.%n", valorRecebido);
        if (troco >= 0) {
            System.out.printf("  Troco: R$ %.2f%n", troco);
        } else {
            System.out.printf("  ATENÇÃO: Valor insuficiente! Faltam R$ %.2f%n", Math.abs(troco));
        }
    }

    @Override
    public String getDescricao() { return "Dinheiro"; }
}
