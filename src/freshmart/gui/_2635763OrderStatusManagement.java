
package freshmart.gui;

import freshmart.database._2635763DatabaseConnection;
import freshmart.patterns._2635763OrderContext;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class _2635763OrderStatusManagement extends JFrame {

    private JTable orderTable;
    private DefaultTableModel tableModel;

    public _2635763OrderStatusManagement() {

        setTitle("FreshMart - Order Status Management");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel heading = new JLabel(
                "Order Status Management", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 23));

        mainPanel.add(heading, BorderLayout.NORTH);

        String[] columns = {
            "Order ID",
            "Customer Name",
            "Delivery Date",
            "Time Slot",
            "Order Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        orderTable = new JTable(tableModel);
        mainPanel.add(new JScrollPane(orderTable),
                BorderLayout.CENTER);

        JButton confirmButton = new JButton("Confirm");
        JButton prepareButton = new JButton("Prepare");
        JButton dispatchButton = new JButton("Out for Delivery");
        JButton deliverButton = new JButton("Delivered");
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));

        buttonPanel.add(confirmButton);
        buttonPanel.add(prepareButton);
        buttonPanel.add(dispatchButton);
        buttonPanel.add(deliverButton);
        buttonPanel.add(refreshButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        confirmButton.addActionListener(e ->
                changeStatus("confirm"));

        prepareButton.addActionListener(e ->
                changeStatus("prepare"));

        dispatchButton.addActionListener(e ->
                changeStatus("dispatch"));

        deliverButton.addActionListener(e ->
                changeStatus("deliver"));

        refreshButton.addActionListener(e -> loadOrders());

        loadOrders();
    }

    private void loadOrders() {

        tableModel.setRowCount(0);

        String sql =
                "SELECT o.order_id, c.full_name, "
                + "o.delivery_date, o.time_slot, o.order_status "
                + "FROM orders o "
                + "JOIN customers c "
                + "ON o.customer_id = c.customer_id "
                + "ORDER BY o.order_id DESC";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                tableModel.addRow(new Object[]{
                    rs.getInt("order_id"),
                    rs.getString("full_name"),
                    rs.getString("delivery_date"),
                    rs.getString("time_slot"),
                    rs.getString("order_status")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Unable to load orders: " + e.getMessage());
        }
    }

    private void changeStatus(String action) {

        int selectedRow = orderTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select an order first.");
            return;
        }

        int orderId = Integer.parseInt(
                tableModel.getValueAt(selectedRow, 0).toString());

        String currentStatus =
                tableModel.getValueAt(selectedRow, 4).toString();

        try {

            _2635763OrderContext context =
                    new _2635763OrderContext(
                            orderId, currentStatus);

            switch (action) {

                case "confirm":
                    context.confirm();
                    break;

                case "prepare":
                    context.prepare();
                    break;

                case "dispatch":
                    context.dispatch();
                    break;

                case "deliver":
                    context.deliver();
                    break;

                default:
                    return;
            }

            JOptionPane.showMessageDialog(this,
                    "Order status updated successfully!");

            loadOrders();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Status update failed: " + e.getMessage());
        }
    }
}
