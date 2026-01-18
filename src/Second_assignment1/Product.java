package Second_assignment1;
// E- Commerce System
public class Product {
    //1- Encapsulation
    private int productId;
    private String name;
    private double price;
    private int stock;

    public Product (int productId, String name, double price, int stock){
        this.productId = productId;
        this.name = name;
        setPrice(price);
        setStock(stock);
    }


    public int getProductId (){

        return productId;
    }

    public String getName (){

        return name;
    }

    public double getPrice (){

        return price;
    }

    public int getStock (){

        return stock;
    }


    public void setProductId (int productId){

        this.productId = productId;
    }


    public void setName(String name) {

        this.name = name;
    }

    public void setPrice(double price) {

        if (price < 0) {
            System.out.println("Invalid Input, The Price can't be negative");
        }
        this.price = price;

    }

    public void setStock(int stock) {

        if (stock < 0) {
            System.out.println("Invalid Input, The Stock can't be negative");
        }
        this.stock = stock;
    }
}
