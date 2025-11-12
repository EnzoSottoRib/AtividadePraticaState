public class NovoState implements iState{
    private Order context;

    public NovoState(Order context){
        this.context = context;
    }

    @Override
    public void pagar(){
        System.out.println("Pagamento efetuado!");
        this.context.setState(new PagoState(context));
    }

    @Override
    public void enviar(){
        System.out.println("O pedido precisa ser pago!");
    }

    @Override
    public void entregar(){
        System.out.println("O pedido precisa ser pago e enviado!");
    }

    @Override
    public void cancelar(){
        System.out.println("Pedido cancelado!");
        this.context.setState(new CanceladoState(context));
    }
}
