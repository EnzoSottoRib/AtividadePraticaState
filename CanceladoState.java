public class CanceladoState {
    private Order context;
    public CanceladoState(Order order){
        this.context = context;
    }

    

    @Override
    public void cancelar(){
        System.out.println("Pedido cancelado!");
        this.context.setState(null);
    }
}
