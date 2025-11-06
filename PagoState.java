public class PagoState {
    private Order context;

    public PagoState(Order context){
        this.context = context;
    }

    @Override
    public void enviar(){
        System.out.println("Pedido enviado!");
        this.context.setState(new )
    }
}
