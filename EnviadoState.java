public class EnviadoState implements iState{
    private Order context;

    public EnviadoState(Order order){
        this.context = context;
    }

    @Override
    public void entregar(){
        System.out.println("Pedido entregue!");
        this.context.setState(null);
    } 
}
