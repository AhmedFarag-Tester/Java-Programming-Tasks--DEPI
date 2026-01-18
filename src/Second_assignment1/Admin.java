package Second_assignment1;

public class Admin extends User {



    public Admin (int userId, String userName, String email){
        super(userId,userName,email);

    }

    public void updateProduct (Product product, double newprice , int stock){

    product.setPrice(newprice);
    product.setStock(stock);
        System.out.println("Product updated successfully");
    }

    @Override
    public void getUserDetails (){
        System.out.println("Amin Details");
        System.out.println("Admin: "+ userName);
        System.out.println("Email: "+ email);

    }
}
