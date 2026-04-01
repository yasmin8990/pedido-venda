public class Pedido {

    private Pagamento pagamento;

    public Pedido(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public void finalizar(double valor) {
        pagamento.pagar(valor);
    }
}