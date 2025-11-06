public class Order {
    private iState state;

    public Order(){
        this.state = new NovoState(this);
    }


    public void setState(iState state){
        this.state = state;
    }

    public void pagar(){

    }
}
