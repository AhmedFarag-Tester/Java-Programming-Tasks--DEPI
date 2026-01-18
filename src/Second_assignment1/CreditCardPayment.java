package Second_assignment1;

public class CreditCardPayment implements Payment{

    @Override
    public void processPayment (double amount){

        System.out.println("Credit Card payment processed"+ amount);
    }
    @Override
    public boolean validateCard (){
        System.out.println("Credit Card validated");
        return true;
    }
}
