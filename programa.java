public class programa {

    public static void main(String[] args) {

        // Troque aqui para testar
        Pagamento pagamento = new PagamentoPix();
        // Pagamento pagamento = new PagamentoCartao();

        Pedido pedido = new Pedido(pagamento);
        pedido.finalizar(100.0);
    }
}