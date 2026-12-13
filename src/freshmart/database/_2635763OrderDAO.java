
package freshmart.database;

import freshmart.model._2635763Invoice;
import freshmart.model._2635763DeliveryOrder;
import freshmart.model._2635763OrderItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class _2635763OrderDAO {

    public boolean saveOrder(_2635763DeliveryOrder order) {

        String orderSQL = "INSERT INTO orders "
                + "(customer_id, delivery_date, time_slot, "
                + "order_status, product_total, discount, "
                + "delivery_fee, tax, final_amount) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        String itemSQL = "INSERT INTO order_items "
                + "(order_id, product_id, quantity, unit_price) "
                + "VALUES (?, ?, ?, ?)";

        Connection con = null;

        try {
            con = _2635763DatabaseConnection.getConnection();

            if (con == null) return false;

            con.setAutoCommit(false);

            int orderId;

            try (PreparedStatement pst = con.prepareStatement(
                    orderSQL, Statement.RETURN_GENERATED_KEYS)) {

                pst.setInt(1, order.getCustomer().getCustomerId());
                pst.setString(2, order.getDeliveryDate());
                pst.setString(3, order.getTimeSlot());
                pst.setString(4, order.getOrderStatus());
                pst.setDouble(5, order.getProductTotal());
                pst.setDouble(6, 0);
                pst.setDouble(7, 0);
                pst.setDouble(8, 0);
                pst.setDouble(9, order.getProductTotal());

                pst.executeUpdate();

                try (ResultSet rs = pst.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException(
                                "Order ID could not be generated.");
                    }
                    orderId = rs.getInt(1);
                }
            }

            try (PreparedStatement pst = con.prepareStatement(itemSQL)) {
                for (_2635763OrderItem item : order.getOrderItems()) {
                    pst.setInt(1, orderId);
                    pst.setInt(2, item.getProduct().getProductId());
                    pst.setInt(3, item.getQuantity());
                    pst.setDouble(4, item.getProduct().getUnitPrice());
                    pst.addBatch();
                }
                pst.executeBatch();
            }

            con.commit();
            order.setOrderId(orderId);
            return true;

        } catch (SQLException e) {
            try {
                if (con != null) con.rollback();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println(e.getMessage());
            return false;

        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<String[]> getCustomerOrders(int customerId) {

        List<String[]> orders = new ArrayList<>();

        String sql = "SELECT order_id, delivery_date, time_slot, "
                + "order_status, final_amount "
                + "FROM orders WHERE customer_id = ? "
                + "ORDER BY order_id DESC";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, customerId);

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    orders.add(new String[]{
                        String.valueOf(rs.getInt("order_id")),
                        rs.getString("delivery_date"),
                        rs.getString("time_slot"),
                        rs.getString("order_status"),
                        String.valueOf(rs.getDouble("final_amount"))
                    });
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return orders;
    }

    public boolean updateOrderStatus(int orderId, String status) {

        String sql = "UPDATE orders SET order_status = ? "
                + "WHERE order_id = ?";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, status);
            pst.setInt(2, orderId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean updateOrderAmounts(
            int orderId, _2635763Invoice invoice) {

        String sql = "UPDATE orders SET "
                + "product_total = ?, "
                + "discount = ?, "
                + "delivery_fee = ?, "
                + "tax = ?, "
                + "final_amount = ? "
                + "WHERE order_id = ?";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setDouble(1, invoice.getProductTotal());
            pst.setDouble(2, invoice.getDiscount());
            pst.setDouble(3, invoice.getDeliveryFee());
            pst.setDouble(4, invoice.getTax());
            pst.setDouble(5, invoice.getFinalAmount());
            pst.setInt(6, orderId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    
public boolean cancelOrder(int orderId, int customerId) {

    String sql = "UPDATE orders SET order_status = 'Cancelled' "
            + "WHERE order_id = ? AND customer_id = ? "
            + "AND order_status IN "
            + "('Pending', 'Confirmed', 'Preparing')";

    try (Connection con =
                 _2635763DatabaseConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, orderId);
        pst.setInt(2, customerId);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println(e.getMessage());
        return false;
      }
    }

public boolean updateOrderStatusIfCurrent(
        int orderId, String currentStatus, String newStatus) {

    String sql = "UPDATE orders SET order_status = ? "
            + "WHERE order_id = ? AND order_status = ?";

    try (Connection con =
                 _2635763DatabaseConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, newStatus);
        pst.setInt(2, orderId);
        pst.setString(3, currentStatus);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println(e.getMessage());
        return false;
    }
}

}
