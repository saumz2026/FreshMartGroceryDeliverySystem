
package freshmart.gui;

import freshmart.database._2635763DatabaseConnection;
import freshmart.model._2635763Customer;
import freshmart.model._2635763Product;
import freshmart.model._2635763OrderItem;
import freshmart.service._2635763OrderService;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import javax.swing.*;

public class _2635763OrderManagement extends JFrame {

    private JComboBox<_2635763Customer> customerCombo;
    private JComboBox<_2635763Product> productCombo;
    private JTextField quantityField;
    private JTextField dateField;
    private JComboBox<String> timeCombo;

    private final _2635763OrderService orderService =
            new _2635763OrderService();

    public _2635763OrderManagement() {

        setTitle("FreshMart - Order Management");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 35, 25, 35));

        JLabel heading = new JLabel(
                "Delivery Order Management", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 12, 18));

        customerCombo = new JComboBox<>();
        productCombo = new JComboBox<>();
        quantityField = new JTextField();
        dateField = new JTextField();

        timeCombo = new JComboBox<>(new String[]{
            "9:00 AM - 12:00 PM",
            "12:00 PM - 3:00 PM",
            "3:00 PM - 6:00 PM"
        });

        formPanel.add(new JLabel("Select Customer:"));
        formPanel.add(customerCombo);

        formPanel.add(new JLabel("Select Product:"));
        formPanel.add(productCombo);

        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(quantityField);

        formPanel.add(new JLabel("Delivery Date (yyyy-MM-dd):"));
        formPanel.add(dateField);

        formPanel.add(new JLabel("Delivery Time Slot:"));
        formPanel.add(timeCombo);

        JButton refreshButton = new JButton("Refresh Lists");
        JButton placeOrderButton = new JButton("Place Order");

        formPanel.add(refreshButton);
        formPanel.add(placeOrderButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        add(mainPanel);

        refreshButton.addActionListener(e -> loadData());
        placeOrderButton.addActionListener(e -> placeOrder());

        loadData();
    }

    private void loadData() {

        customerCombo.removeAllItems();
        productCombo.removeAllItems();

        loadCustomers();
        loadProducts();

        customerCombo.setSelectedIndex(-1);
        productCombo.setSelectedIndex(-1);
    }

    private void loadCustomers() {

        String sql = "SELECT * FROM customers ORDER BY full_name";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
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
    }

    private void loadProducts() {

        String sql = "SELECT * FROM products "
           + "WHERE stock_quantity > 10 "
           + "ORDER BY product_name";
        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                _2635763Product product =
                        new _2635763Product(
                                rs.getInt("product_id"),
                                rs.getString("product_name"),
                                rs.getString("category"),
                                rs.getDouble("unit_price"),
                                rs.getInt("stock_quantity"),
                                rs.getString("status")
                        );

                productCombo.addItem(product);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Unable to load products: " + e.getMessage());
        }
    }

    private void placeOrder() {

        _2635763Customer customer =
                (_2635763Customer) customerCombo.getSelectedItem();

        _2635763Product product =
                (_2635763Product) productCombo.getSelectedItem();

        if (customer == null) {
            JOptionPane.showMessageDialog(this,
                    "Please register and select a customer.");
            return;
        }

        if (product == null) {
            JOptionPane.showMessageDialog(this,
                    "No In Stock products are available for ordering.");
            return;
        }

        int quantity;

        try {
            quantity = Integer.parseInt(quantityField.getText().trim());

            if (quantity <= 0) {
                throw new NumberFormatException();
            }

            if (quantity > product.getStockQuantity()) {
                JOptionPane.showMessageDialog(this,
                        "Insufficient stock. Available quantity: "
                        + product.getStockQuantity());
                return;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid quantity within available stock.");
            return;
        }

        String deliveryDate = dateField.getText().trim();

        try {
            LocalDate selectedDate = LocalDate.parse(deliveryDate);

            if (!selectedDate.isAfter(LocalDate.now())) {
                JOptionPane.showMessageDialog(this,
                        "Delivery date must be a future date.");
                return;
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Enter the delivery date in yyyy-MM-dd format.");
            return;
        }

        String timeSlot =
                (String) timeCombo.getSelectedItem();

        _2635763OrderItem item =
                new _2635763OrderItem(product, quantity);

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Customer: " + customer.getFullName()
                + "\nProduct: " + product.getProductName()
                + "\nQuantity: " + quantity
                + "\nDelivery Date: " + deliveryDate
                + "\nTime Slot: " + timeSlot
                + "\n\nProceed with this order?",
                "Confirm Order",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        boolean success = orderService.placeOrder(
                customer,
                deliveryDate,
                timeSlot,
                item
        );

        if (success) {
            JOptionPane.showMessageDialog(this,
                    "Order placed successfully!");

            quantityField.setText("");
            dateField.setText("");
            loadData();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Order could not be completed. "
                    + "Check the NetBeans output for details.");
        }
    }

    @Override
    public String toString() {
        return "Order Management";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new _2635763OrderManagement().setVisible(true));
    }
}
