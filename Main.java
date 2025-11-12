public class Main {
    public static void main(String[] args) {
        Order order = new Order();
    
        order.enviar();
        order.pagar();
        order.enviar();
        order.entregar();
        order.cancelar();
    }
}
