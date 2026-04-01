public class PagamentoCartao implements Pagamento {


    public void pagar(double valor) {
        System.out.println("Pagamento via Cartão no valor de: " + valor);
    }
}