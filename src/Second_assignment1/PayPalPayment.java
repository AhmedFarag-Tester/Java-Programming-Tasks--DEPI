package Second_assignment1;

public class PayPalPayment implements Payment{

    @Override
    public void processPayment(double amount){
        System.out.println("PayPal Payment processed: " +amount);
    }

    @Override
    public boolean validateCard(){
        System.out.println("PayPal Account validated");
        return true;
    }
}
