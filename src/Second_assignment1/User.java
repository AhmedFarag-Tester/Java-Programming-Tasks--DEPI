package Second_assignment1;

public class User {
    //2- Inheritance
    protected int userId;
    protected String userName;
    protected String email;

    public User (int userId, String userName, String email){
        this.userId = userId;
        this.userName = userName;
        this.email = email;
    }
     public void getUserDetails (){
         System.out.println("User ID: "+ userId);
         System.out.println("Name: "+ userName);
         System.out.println("Email: "+ email);
     }
}
