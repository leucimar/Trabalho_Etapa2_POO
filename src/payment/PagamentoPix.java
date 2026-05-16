package payment;

public class PagamentoPix implements FormaPagamento {

    private String chavePix;

    public PagamentoPix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.printf("  Pagamento via PIX para chave [%s]: R$ %.2f — aprovado instantaneamente.%n",
            chavePix, valor);
    }

    @Override
    public String getDescricao() { return "Pix (" + chavePix + ")"; }
}
