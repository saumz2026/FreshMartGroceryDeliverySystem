
package freshmart.database;

import freshmart.model._2635763Invoice;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class _2635763InvoiceDAO {

    public boolean saveInvoice(_2635763Invoice invoice) {

        String sql = "INSERT INTO invoices "
                + "(order_id, invoice_date, final_amount) "
                + "VALUES (?, CURRENT_TIMESTAMP, ?)";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setInt(1, invoice.getOrderId());
            pst.setDouble(2, invoice.getFinalAmount());

            int result = pst.executeUpdate();

            if (result > 0) {
                try (ResultSet rs = pst.getGeneratedKeys()) {
                    if (rs.next()) {
                        invoice.setInvoiceId(rs.getInt(1));
                    }
                }
                return true;
            }

        } catch (SQLException e) {
            System.out.println(
                    "Invoice error: " + e.getMessage());
        }

        return false;
    }

    public List<String[]> getInvoiceDetails(int orderId) {

        List<String[]> details = new ArrayList<>();

        String sql = """
            SELECT
                i.invoice_id,
                i.invoice_date,
                o.order_id,
                c.full_name,
                c.nic,
                c.contact_number,
                c.delivery_address,
                c.email,
                p.product_id,
                p.product_name,
                p.category,
                oi.unit_price,
                oi.quantity,
                o.product_total,
                o.discount,
                o.delivery_fee,
                o.tax,
                o.final_amount
            FROM invoices i
            JOIN orders o ON i.order_id = o.order_id
            JOIN customers c ON o.customer_id = c.customer_id
            JOIN order_items oi ON o.order_id = oi.order_id
            JOIN products p ON oi.product_id = p.product_id
            WHERE o.order_id = ?
            """;

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, orderId);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    details.add(new String[]{
                        rs.getString("invoice_id"),
                        rs.getString("invoice_date"),
                        rs.getString("order_id"),
                        rs.getString("full_name"),
                        rs.getString("nic"),
                        rs.getString("contact_number"),
                        rs.getString("delivery_address"),
                        rs.getString("email"),
                        rs.getString("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getString("unit_price"),
                        rs.getString("quantity"),
                        rs.getString("product_total"),
                        rs.getString("discount"),
                        rs.getString("delivery_fee"),
                        rs.getString("tax"),
                        rs.getString("final_amount")
                    });
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Could not retrieve invoice: " + e.getMessage());
        }

        return details;
    }
}
