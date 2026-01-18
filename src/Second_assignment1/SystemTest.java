package Second_assignment1;

public class SystemTest {
    public static void main(String[] args) {

      Product product = new Product(1, "laptop",5550,5);
      Customer customer = new Customer(250,"Ahmed","ahmed@email.com");
      Admin admin = new Admin(1,"Admin","admin@email.com");

        customer.getUserDetails();
        customer.placeOrder(1);
        customer.placeOrder(1,2);

        admin.updateProduct(product , 2200,10);

        Payment payment1 = new CreditCardPayment();
        payment1.processPayment(2200);

        Payment payment2 = new PayPalPayment ();
        payment2.processPayment(2200);

    }
}
