package Second_assignment1;

public class Customer extends User {



    public Customer (int userId, String userName, String email){
        super(userId,userName,email);

    }
    // over loading
   public void placeOrder (int productId) {
       System.out.println("Order placed for product ID: " + productId);

   }

   public void placeOrder (int productId ,int quantity){
           System.out.println("Order placed for product ID: "+ productId+ "\n with quantaty: "+ quantity);
       }

      @Override
    public void getUserDetails (){
          System.out.println("Customer Details");
        System.out.println("Name: "+ userName);
        System.out.println("Email: "+ email);
    }
}
