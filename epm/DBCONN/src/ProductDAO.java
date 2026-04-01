import java.sql.*;

public class ProductDAO {

    // ADD PRODUCT
    public void addProduct(Product p) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO products(product_id,name,category,price,stock,brand) VALUES(?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, p.product_id);
            ps.setString(2, p.name);
            ps.setString(3, p.category);
            ps.setDouble(4, p.price);
            ps.setInt(5, p.stock);
            ps.setString(6, p.brand);

            ps.executeUpdate();
            System.out.println("Product Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW ALL
    public void getAllProducts() {
        try {
            Connection conn = DBConnection.getConnection();

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("product_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("category") + " | " +
                        rs.getDouble("price") + " | " +
                        rs.getInt("stock") + " | " +
                        rs.getString("brand")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW BY ID
    public void getProductById(int id) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM products WHERE product_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                        rs.getInt("product_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("category") + " | " +
                        rs.getDouble("price") + " | " +
                        rs.getInt("stock") + " | " +
                        rs.getString("brand")
                );
            } else {
                System.out.println("Product Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 UPDATE PRICE
    public void updatePrice(int id, double price) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE products SET price=? WHERE product_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1, price);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Price Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 UPDATE STOCK
    public void updateStock(int id, int stock) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE products SET stock=? WHERE product_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, stock);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Stock Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 UPDATE CATEGORY
    public void updateCategory(int id, String category) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE products SET category=? WHERE product_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, category);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Category Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteProduct(int id) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM products WHERE product_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Product Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // PURCHASE (DECREASE STOCK)
    public void purchaseProduct(int id, int qty) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE products SET stock = stock - ? WHERE product_id=? AND stock >= ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, qty);
            ps.setInt(2, id);
            ps.setInt(3, qty);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Product Purchased");
            else
                System.out.println("Not enough stock");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // RESTOCK (INCREASE STOCK)
    public void restockProduct(int id, int qty) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE products SET stock = stock + ? WHERE product_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, qty);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Stock Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
