
package freshmart.gui;

import freshmart.database._2635763DatabaseConnection;
import freshmart.database._2635763OrderDAO;
import freshmart.model._2635763Customer;
import freshmart.patterns._2635763OrderContext;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class _2635763OrderHistory extends JFrame {

    private JComboBox<_2635763Customer> customerCombo;
    private JTable orderTable;
    private DefaultTableModel tableModel;

    private final _2635763OrderDAO orderDAO =
            new _2635763OrderDAO();

    public _2635763OrderHistory() {

        setTitle("FreshMart - Customer Order History");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel heading = new JLabel(
                "Customer Order History", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 23));

        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new FlowLayout());

        customerCombo = new JComboBox<>();
        JButton viewButton = new JButton("View Orders");

        topPanel.add(new JLabel("Select Customer:"));
        topPanel.add(customerCombo);
        topPanel.add(viewButton);

        String[] columns = {
            "Order ID",
            "Delivery Date",
            "Time Slot",
            "Order Status",
            "Final Amount (LKR)"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        orderTable = new JTable(tableModel);

        mainPanel.add(topPanel, BorderLayout.BEFORE_FIRST_LINE);
        mainPanel.add(new JScrollPane(orderTable),
                BorderLayout.CENTER);

        JButton cancelButton =
                new JButton("Cancel Selected Order");

        JButton refreshButton = new JButton("Refresh");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(cancelButton);
        bottomPanel.add(refreshButton);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadCustomers();

        viewButton.addActionListener(e -> loadOrders());
        cancelButton.addActionListener(e -> cancelSelectedOrder());
        refreshButton.addActionListener(e -> loadOrders());
    }

    private void loadCustomers() {

        String sql =
                "SELECT * FROM customers ORDER BY full_name";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst =
                     con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                _2635763Customer customer =
                        new _2635763Customer(
                                rs.getInt("customer_id"),
                                rs.getString("nic"),
                                rs.getString("full_name"),
                                rs.getString("contact_number"),
                                rs.getString("delivery_address"),
                                rs.getString("email")
                        );

                customerCombo.addItem(customer);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Unable to load customers: " + e.getMessage());
        }

        customerCombo.setSelectedIndex(-1);
    }

    private void loadOrders() {

        _2635763Customer customer =
                (_2635763Customer) customerCombo.getSelectedItem();

        if (customer == null) {

            JOptionPane.showMessageDialog(this,
                    "Please select a customer.");
            return;
        }

        tableModel.setRowCount(0);

        for (String[] order :
                orderDAO.getCustomerOrders(
                        customer.getCustomerId())) {

            tableModel.addRow(order);
        }

        if (tableModel.getRowCount() == 0) {

            JOptionPane.showMessageDialog(this,
                    "No previous orders found for this customer.");
        }
    }

    private void cancelSelectedOrder() {

        int selectedRow = orderTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select an order to cancel.");
            return;
        }

        _2635763Customer customer =
                (_2635763Customer) customerCombo.getSelectedItem();

        if (customer == null) {

            JOptionPane.showMessageDialog(this,
                    "Please select a customer.");
            return;
        }

        int orderId = Integer.parseInt(
                tableModel.getValueAt(selectedRow, 0).toString());

        String status =
                tableModel.getValueAt(selectedRow, 3).toString();

        if (!status.equalsIgnoreCase("Pending")
                && !status.equalsIgnoreCase("Confirmed")
                && !status.equalsIgnoreCase("Preparing")) {

            JOptionPane.showMessageDialog(this,
                    "This order cannot be cancelled because "
                    + "it has reached " + status + " status.");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel Order ID "
                + orderId + "?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            _2635763OrderContext orderContext =
                    new _2635763OrderContext(orderId, status);

            orderContext.cancel();

            JOptionPane.showMessageDialog(this,
                    "Order cancelled successfully!");

            loadOrders();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Order could not be cancelled: "
                    + e.getMessage());
        }
    }
}
