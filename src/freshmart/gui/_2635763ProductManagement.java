
package freshmart.gui;

import freshmart.database._2635763DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class _2635763ProductManagement extends JFrame {

    private JTextField nameField;
    private JTextField priceField;
    private JTextField stockField;
    private JComboBox<String> categoryBox;
    private JComboBox<String> statusBox;
    private JTable productTable;
    private DefaultTableModel tableModel;

    public _2635763ProductManagement() {

        setTitle("FreshMart - Product Management");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel heading = new JLabel("Product Management");
        heading.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        formPanel.add(new JLabel("Product Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Category:"));
        categoryBox = new JComboBox<>(new String[]{
            "Vegetables",
            "Fruits",
            "Dairy",
            "Household Essentials"
        });
        formPanel.add(categoryBox);

        formPanel.add(new JLabel("Unit Price (LKR):"));
        priceField = new JTextField();
        formPanel.add(priceField);

        formPanel.add(new JLabel("Stock Quantity:"));
        stockField = new JTextField();
        formPanel.add(stockField);

        formPanel.add(new JLabel("Product Status:"));
        statusBox = new JComboBox<>(new String[]{
            "In Stock", "Low Stock", "Out of Stock"
        });
        statusBox.setEnabled(false);
        formPanel.add(statusBox);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addButton = new JButton("Add Product");
        JButton updateButton = new JButton("Update Product");
        JButton deleteButton = new JButton("Delete Product");
        JButton clearButton = new JButton("Clear");
        JButton refreshButton = new JButton("Refresh");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        tableModel = new DefaultTableModel(
                new String[]{
                    "Product ID", "Product Name", "Category",
                    "Unit Price", "Stock Quantity", "Status"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(productTable);

        JPanel headerPanel = new JPanel(new BorderLayout(10, 10));
        headerPanel.add(heading, BorderLayout.NORTH);
        headerPanel.add(topPanel, BorderLayout.CENTER);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        addButton.addActionListener(e -> addProduct());
        updateButton.addActionListener(e -> updateProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadProducts());

        stockField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            private void updateStatus() {
                String value = stockField.getText().trim();

                try {
                    if (!value.isEmpty()) {
                        int quantity = Integer.parseInt(value);
                        if (quantity >= 0) {
                            statusBox.setSelectedItem(
                                    getStockStatus(quantity));
                        }
                    }
                } catch (NumberFormatException e) {
                    // Invalid input will be checked when saving.
                }
            }

            @Override
            public void insertUpdate(
                    javax.swing.event.DocumentEvent e) {
                updateStatus();
            }

            @Override
            public void removeUpdate(
                    javax.swing.event.DocumentEvent e) {
                updateStatus();
            }

            @Override
            public void changedUpdate(
                    javax.swing.event.DocumentEvent e) {
                updateStatus();
            }
        });

        productTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectProduct();
            }
        });

        loadProducts();
    }

    private String getStockStatus(int quantity) {

        if (quantity == 0) {
            return "Out of Stock";
        } else if (quantity <= 10) {
            return "Low Stock";
        } else {
            return "In Stock";
        }
    }

    private void addProduct() {

        if (!validateFields()) {
            return;
        }

        int quantity = Integer.parseInt(stockField.getText().trim());
        String status = getStockStatus(quantity);

        String sql = "INSERT INTO products "
                + "(product_name, category, unit_price, "
                + "stock_quantity, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, nameField.getText().trim());
            pst.setString(2, categoryBox.getSelectedItem().toString());
            pst.setDouble(3, Double.parseDouble(priceField.getText().trim()));
            pst.setInt(4, quantity);
            pst.setString(5, status);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Product added successfully!\nStock Status: " + status);

            clearFields();
            loadProducts();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error adding product: " + e.getMessage());
        }
    }

    private void updateProduct() {

        int row = productTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a product from the table.");
            return;
        }

        if (!validateFields()) {
            return;
        }

        int productId = Integer.parseInt(
                tableModel.getValueAt(row, 0).toString());

        int quantity = Integer.parseInt(stockField.getText().trim());
        String status = getStockStatus(quantity);

        String sql = "UPDATE products SET product_name=?, "
                + "category=?, unit_price=?, stock_quantity=?, "
                + "status=? WHERE product_id=?";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, nameField.getText().trim());
            pst.setString(2, categoryBox.getSelectedItem().toString());
            pst.setDouble(3, Double.parseDouble(priceField.getText().trim()));
            pst.setInt(4, quantity);
            pst.setString(5, status);
            pst.setInt(6, productId);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Product updated successfully!\nStock Status: " + status);

            clearFields();
            loadProducts();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error updating product: " + e.getMessage());
        }
    }

    private void deleteProduct() {

        int row = productTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a product to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int productId = Integer.parseInt(
                tableModel.getValueAt(row, 0).toString());

        String sql = "DELETE FROM products WHERE product_id=?";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, productId);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Product deleted successfully!");

            clearFields();
            loadProducts();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error deleting product: " + e.getMessage());
        }
    }

    private void loadProducts() {

        tableModel.setRowCount(0);

        String sql = "SELECT * FROM products ORDER BY product_id";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                int quantity = rs.getInt("stock_quantity");
                String status = getStockStatus(quantity);

                tableModel.addRow(new Object[]{
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("unit_price"),
                    quantity,
                    status
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading products: " + e.getMessage());
        }
    }

    private void selectProduct() {

        int row = productTable.getSelectedRow();

        if (row >= 0) {

            nameField.setText(
                    tableModel.getValueAt(row, 1).toString());

            categoryBox.setSelectedItem(
                    tableModel.getValueAt(row, 2).toString());

            priceField.setText(
                    tableModel.getValueAt(row, 3).toString());

            stockField.setText(
                    tableModel.getValueAt(row, 4).toString());

            statusBox.setSelectedItem(
                    getStockStatus(Integer.parseInt(
                            tableModel.getValueAt(row, 4).toString())));
        }
    }

    private boolean validateFields() {

        try {
            if (nameField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Enter the product name.");
            }

            double price = Double.parseDouble(
                    priceField.getText().trim());

            int stock = Integer.parseInt(
                    stockField.getText().trim());

            if (price <= 0 || stock < 0) {
                throw new IllegalArgumentException(
                        "Price must be positive and stock cannot be negative.");
            }

            return true;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid price and stock quantity.");
            return false;

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            return false;
        }
    }

    private void clearFields() {

        nameField.setText("");
        priceField.setText("");
        stockField.setText("");
        categoryBox.setSelectedIndex(0);
        statusBox.setSelectedIndex(0);
        productTable.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new _2635763ProductManagement().setVisible(true));
    }
}
