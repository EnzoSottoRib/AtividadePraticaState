public class PagoState implements iState{
    private Order context;

    public PagoState(Order context){
        this.context = context;
    }

    @Override
    public void pagar(){
        System.out.println("Pagamento já foi efetuado!");
    }

    @Override
    public void enviar(){
        System.out.println("Pedido enviado!");
        this.context.setState(new EnviadoState(context));
    }

    @Override
    public void entregar(){
        System.out.println("Necessário enviar primeiro!");
    }

    @Override
    public void cancelar(){
        System.out.println("Pedido cancelado!");
        this.context.setState(new CanceladoState(context));
    }
}
