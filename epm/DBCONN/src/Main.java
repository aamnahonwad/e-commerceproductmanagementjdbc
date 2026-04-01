import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        while (true) {

            System.out.println("\n===== PRODUCT MANAGEMENT MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. View Product by ID");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Purchase Product");
            System.out.println("7. Restock Product");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Stock: ");
                    int stock = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Brand: ");
                    String brand = sc.nextLine();

                    dao.addProduct(new Product(id, name, category, price, stock, brand));
                    break;

                case 2:
                    dao.getAllProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    dao.getProductById(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int uid = sc.nextInt();

                    System.out.println("What do you want to update?");
                    System.out.println("1. Price");
                    System.out.println("2. Stock");
                    System.out.println("3. Category");

                    int updateChoice = sc.nextInt();
                    sc.nextLine();

                    switch (updateChoice) {

                        case 1:
                            System.out.print("Enter New Price: ");
                            double newPrice = sc.nextDouble();
                            dao.updatePrice(uid, newPrice);
                            break;

                        case 2:
                            System.out.print("Enter New Stock: ");
                            int newStock = sc.nextInt();
                            dao.updateStock(uid, newStock);
                            break;

                        case 3:
                            System.out.print("Enter New Category: ");
                            String newCat = sc.nextLine();
                            dao.updateCategory(uid, newCat);
                            break;

                        default:
                            System.out.println("Invalid choice");
                    }
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    dao.deleteProduct(sc.nextInt());
                    break;

                case 6:
                    System.out.print("Enter Product ID: ");
                    int pid = sc.nextInt();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    dao.purchaseProduct(pid, qty);
                    break;

                case 7:
                    System.out.print("Enter Product ID: ");
                    int rid = sc.nextInt();

                    System.out.print("Quantity to add: ");
                    int rqty = sc.nextInt();

                    dao.restockProduct(rid, rqty);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
