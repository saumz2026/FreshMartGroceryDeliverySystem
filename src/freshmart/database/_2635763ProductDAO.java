
package freshmart.database;

import freshmart.model._2635763Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class _2635763ProductDAO {

    // Calculate product status from stock quantity
    private String getStockStatus(int quantity) {

        if (quantity == 0) {
            return "Out of Stock";
        } else if (quantity <= 10) {
            return "Low Stock";
        } else {
            return "In Stock";
        }
    }

    public boolean addProduct(_2635763Product product) {

        String sql = "INSERT INTO products "
                + "(product_name, category, unit_price, "
                + "stock_quantity, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection con =
                _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, product.getProductName());
            pst.setString(2, product.getCategory());
            pst.setDouble(3, product.getUnitPrice());
            pst.setInt(4, product.getStockQuantity());
            pst.setString(5, getStockStatus(product.getStockQuantity()));

            pst.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public void viewProducts() {

        String sql = "SELECT * FROM products";

        try (Connection con =
                _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                int quantity = rs.getInt("stock_quantity");

                System.out.println(
                        rs.getInt("product_id") + " | "
                        + rs.getString("product_name") + " | "
                        + rs.getString("category") + " | "
                        + rs.getDouble("unit_price") + " | "
                        + quantity + " | "
                        + getStockStatus(quantity)
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public boolean updateProduct(_2635763Product product) {

        String sql = "UPDATE products SET product_name=?, "
                + "category=?, unit_price=?, stock_quantity=?, "
                + "status=? WHERE product_id=?";

        try (Connection con =
                _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, product.getProductName());
            pst.setString(2, product.getCategory());
            pst.setDouble(3, product.getUnitPrice());
            pst.setInt(4, product.getStockQuantity());
            pst.setString(5, getStockStatus(product.getStockQuantity()));
            pst.setInt(6, product.getProductId());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean deleteProduct(int productId) {

        String sql = "DELETE FROM products WHERE product_id=?";

        try (Connection con =
                _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, productId);
            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public void searchProduct(String keyword) {

        String sql = "SELECT * FROM products "
                + "WHERE product_name LIKE ? "
                + "OR CAST(product_id AS TEXT) LIKE ?";

        try (Connection con =
                _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, "%" + keyword + "%");
            pst.setString(2, "%" + keyword + "%");

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    System.out.println(
                            rs.getInt("product_id") + " - "
                            + rs.getString("product_name")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewByCategory(String category) {

        String sql = "SELECT * FROM products WHERE category=?";

        try (Connection con =
                _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, category);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    System.out.println(
                            rs.getInt("product_id") + " - "
                            + rs.getString("product_name")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Check whether enough stock is available
    public boolean checkStock(int productId, int quantity) {

        String sql = "SELECT stock_quantity FROM products "
                   + "WHERE product_id = ?";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, productId);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("stock_quantity") >= quantity;
                }
            }

        } catch (Exception e) {
            System.out.println("Stock check failed: " + e.getMessage());
        }

        return false;
    }

    // Reduce stock and automatically update product status
    public boolean reduceStock(int productId, int quantity) {

        String sql = "UPDATE products "
                   + "SET stock_quantity = stock_quantity - ?, "
                   + "status = CASE "
                   + "WHEN stock_quantity - ? = 0 THEN 'Out of Stock' "
                   + "WHEN stock_quantity - ? <= 10 THEN 'Low Stock' "
                   + "ELSE 'In Stock' END "
                   + "WHERE product_id = ? AND stock_quantity >= ?";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, quantity);
            pst.setInt(2, quantity);
            pst.setInt(3, quantity);
            pst.setInt(4, productId);
            pst.setInt(5, quantity);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Stock update failed: " + e.getMessage());
        }

        return false;
    }
}
