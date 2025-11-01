public class NovoState implements OrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("Pagamento realizado com sucesso!");
        order.setState(new PagoState());
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Não é possível enviar. O pedido ainda não foi pago.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Não é possível entregar. O pedido ainda não foi pago.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado com sucesso.");
        order.setState(new CanceladoState());
    }
}