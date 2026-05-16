package payment;

public class PagamentoCartaoCredito implements FormaPagamento {

    private String ultimos4Digitos;
    private int    parcelas;

    public PagamentoCartaoCredito(String ultimos4Digitos, int parcelas) {
        this.ultimos4Digitos = ultimos4Digitos;
        this.parcelas        = Math.max(1, parcelas);
    }

    @Override
    public void processarPagamento(double valor) {
        double valorParcela = valor / parcelas;
        System.out.printf("  Pagamento no CARTÃO DE CRÉDITO (final %s): R$ %.2f em %dx de R$ %.2f%n",
            ultimos4Digitos, valor, parcelas, valorParcela);
    }

    @Override
    public String getDescricao() {
        return "Cartão de Crédito (" + parcelas + "x)";
    }
}
