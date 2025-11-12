public class CanceladoState implements iState{
    private Order context;
    public CanceladoState(Order order){
        this.context = context;
    }

    @Override
    public void pagar(){
        System.out.println("O pedido foi cancelado!");
    }

    @Override
    public void enviar(){
        System.out.println("O pedido foi cancelado!");
    }

    @Override
    public void entregar(){
        System.out.println("O pedido foi cancelado!");
    }

    @Override
    public void cancelar(){
        System.out.println("Pedido já cancelado!");
    }
}
