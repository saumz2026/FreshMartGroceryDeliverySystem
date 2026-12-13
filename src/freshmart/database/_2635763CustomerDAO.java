
package freshmart.database;

import freshmart.model._2635763Customer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class _2635763CustomerDAO {

    public boolean registerCustomer(_2635763Customer customer) {

        String sql = """
            INSERT INTO customers
            (nic, full_name, contact_number,
             delivery_address, email)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection connection =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, customer.getNic());
            statement.setString(2, customer.getFullName());
            statement.setString(3, customer.getContactNumber());
            statement.setString(4, customer.getDeliveryAddress());
            statement.setString(5, customer.getEmail());

            statement.executeUpdate();

            System.out.println("Customer registered successfully!");
            return true;

        } catch (SQLException e) {
            System.out.println("Customer registration failed: "
                    + e.getMessage());
            return false;
        }
    }

    public void viewCustomers() {

        String sql = "SELECT * FROM customers";

        try (Connection connection =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                System.out.println(
                    result.getInt("customer_id") + " | "
                    + result.getString("full_name") + " | "
                    + result.getString("nic") + " | "
                    + result.getString("contact_number") + " | "
                    + result.getString("email")
                );
            }

        } catch (SQLException e) {
            System.out.println("Unable to retrieve customers: "
                    + e.getMessage());
        }
    }
}
