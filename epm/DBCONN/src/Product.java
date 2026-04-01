public class Product {

    int product_id;
    String name;
    String category;
    double price;
    int stock;
    String brand;

    public Product(int product_id, String name, String category, double price, int stock, String brand) {
        this.product_id = product_id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.brand = brand;
    }
}
