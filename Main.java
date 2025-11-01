public class Main {
    public static void main(String[] args) {
        Order pedido = new Order();

        pedido.enviar();     // Não pode enviar
        pedido.pagar();      // Paga o pedido
        pedido.enviar();     // Envia o pedido
        pedido.entregar();   // Entrega o pedido
        pedido.cancelar();   // Não pode cancelar
    }
}