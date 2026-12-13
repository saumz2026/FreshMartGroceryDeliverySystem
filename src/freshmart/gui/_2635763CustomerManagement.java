
package freshmart.gui;

import freshmart.database._2635763DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class _2635763CustomerManagement extends JFrame {

    private JTextField searchField;
    private JTextField nicField;
    private JTextField nameField;
    private JTextField contactField;
    private JTextField addressField;
    private JTextField emailField;

    private JTable customerTable;
    private DefaultTableModel tableModel;

    public _2635763CustomerManagement() {

        setTitle("FreshMart - Customer Management");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel heading = new JLabel("Customer Management");
        heading.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        formPanel.add(new JLabel("NIC Number:"));
        nicField = new JTextField();
        formPanel.add(nicField);

        formPanel.add(new JLabel("Full Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Contact Number:"));
        contactField = new JTextField();
        formPanel.add(contactField);

        formPanel.add(new JLabel("Delivery Address:"));
        addressField = new JTextField();
        formPanel.add(addressField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton updateButton = new JButton("Update Customer");
        JButton deleteButton = new JButton("Delete Customer");
        JButton clearButton = new JButton("Clear");
        JButton refreshButton = new JButton("Refresh");

        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        JPanel detailsPanel = new JPanel(new BorderLayout(10, 10));
        detailsPanel.add(formPanel, BorderLayout.CENTER);
        detailsPanel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        searchPanel.add(new JLabel("Search by NIC or Name:"));

        searchField = new JTextField(20);
        searchPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(detailsPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        tableModel = new DefaultTableModel(
                new String[]{
                    "Customer ID", "NIC", "Full Name",
                    "Contact", "Address", "Email"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customerTable = new JTable(tableModel);
        customerTable = new JTable(tableModel);

JScrollPane scrollPane = new JScrollPane(customerTable);

JPanel headerPanel = new JPanel(new BorderLayout(10, 10));

headerPanel.add(heading, BorderLayout.NORTH);
headerPanel.add(topPanel, BorderLayout.CENTER);

mainPanel.add(headerPanel, BorderLayout.NORTH);
mainPanel.add(scrollPane, BorderLayout.CENTER);

add(mainPanel);


add(mainPanel);

        add(mainPanel);

        updateButton.addActionListener(e -> updateCustomer());
        deleteButton.addActionListener(e -> deleteCustomer());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadCustomers());
        searchButton.addActionListener(e -> searchCustomers());
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            loadCustomers();
        });

        customerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectCustomer();
            }
        });

        loadCustomers();
    }

    private void loadCustomers() {

        tableModel.setRowCount(0);

        String sql = "SELECT * FROM customers ORDER BY customer_id";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("customer_id"),
                    rs.getString("nic"),
                    rs.getString("full_name"),
                    rs.getString("contact_number"),
                    rs.getString("delivery_address"),
                    rs.getString("email")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading customers: " + e.getMessage());
        }
    }

    private void searchCustomers() {

        tableModel.setRowCount(0);

        String search = searchField.getText().trim();

        String sql = "SELECT * FROM customers "
                + "WHERE nic LIKE ? OR full_name LIKE ? "
                + "ORDER BY customer_id";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, "%" + search + "%");
            pst.setString(2, "%" + search + "%");

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {
                    tableModel.addRow(new Object[]{
                        rs.getInt("customer_id"),
                        rs.getString("nic"),
                        rs.getString("full_name"),
                        rs.getString("contact_number"),
                        rs.getString("delivery_address"),
                        rs.getString("email")
                    });
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Search failed: " + e.getMessage());
        }
    }

    private void selectCustomer() {

        int row = customerTable.getSelectedRow();

        if (row >= 0) {
            nicField.setText(
                    tableModel.getValueAt(row, 1).toString());

            nameField.setText(
                    tableModel.getValueAt(row, 2).toString());

            contactField.setText(
                    tableModel.getValueAt(row, 3).toString());

            addressField.setText(
                    tableModel.getValueAt(row, 4).toString());

            emailField.setText(
                    tableModel.getValueAt(row, 5).toString());
        }
    }

    private void updateCustomer() {

        int row = customerTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a customer.");
            return;
        }

        if (nicField.getText().trim().isEmpty()
                || nameField.getText().trim().isEmpty()
                || contactField.getText().trim().isEmpty()
                || addressField.getText().trim().isEmpty()
                || emailField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields.");
            return;
        }

        int customerId = Integer.parseInt(
                tableModel.getValueAt(row, 0).toString());

        String sql = "UPDATE customers SET nic=?, full_name=?, "
                + "contact_number=?, delivery_address=?, email=? "
                + "WHERE customer_id=?";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, nicField.getText().trim());
            pst.setString(2, nameField.getText().trim());
            pst.setString(3, contactField.getText().trim());
            pst.setString(4, addressField.getText().trim());
            pst.setString(5, emailField.getText().trim());
            pst.setInt(6, customerId);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Customer updated successfully!");

            clearFields();
            loadCustomers();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Update failed: " + e.getMessage());
        }
    }

    private void deleteCustomer() {

        int row = customerTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a customer.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this customer?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int customerId = Integer.parseInt(
                tableModel.getValueAt(row, 0).toString());

        String sql = "DELETE FROM customers WHERE customer_id=?";

        try (Connection con =
                     _2635763DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, customerId);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Customer deleted successfully!");

            clearFields();
            loadCustomers();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Delete failed: " + e.getMessage());
        }
    }

    private void clearFields() {
        nicField.setText("");
        nameField.setText("");
        contactField.setText("");
        addressField.setText("");
        emailField.setText("");
        customerTable.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new _2635763CustomerManagement().setVisible(true));
    }
}
