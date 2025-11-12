public class EnviadoState implements iState{
    private Order context;

    public EnviadoState(Order order){
        this.context = context;
    }

    @Override
    public void pagar(){
        System.out.println("Pagamento já foi efetuado!");
    }

    @Override
    public void enviar(){
        System.out.println("Pedido já enviado!");
    }

    @Override
    public void entregar(){
        System.out.println("Pedido sendo entregue!");
        this.context.setState(new EntregueState(context));
    }
    
    @Override
    public void cancelar(){
        System.out.println("Pedido não pode ser cancelado!");
    }

}
