
package freshmart.gui;

import freshmart.model._2635763Customer;
import freshmart.database._2635763CustomerDAO;

import javax.swing.*;
import java.awt.*;

public class _2635763CustomerRegistration extends JFrame {

    private JTextField nicField;
    private JTextField nameField;
    private JTextField contactField;
    private JTextField addressField;
    private JTextField emailField;

    private _2635763CustomerDAO customerDAO;

    public _2635763CustomerRegistration() {

        customerDAO = new _2635763CustomerDAO();

        setTitle("FreshMart - Customer Registration");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel heading = new JLabel("Customer Registration");
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        panel.add(heading);
        panel.add(new JLabel(""));

        panel.add(new JLabel("NIC Number:"));
        nicField = new JTextField();
        panel.add(nicField);

        panel.add(new JLabel("Full Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Contact Number:"));
        contactField = new JTextField();
        panel.add(contactField);

        panel.add(new JLabel("Delivery Address:"));
        addressField = new JTextField();
        panel.add(addressField);

        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        JButton registerButton = new JButton("Register Customer");
        JButton clearButton = new JButton("Clear");

        panel.add(registerButton);
        panel.add(clearButton);

        add(panel);

        registerButton.addActionListener(e -> registerCustomer());
        clearButton.addActionListener(e -> clearFields());
    }

    private void registerCustomer() {

        String nic = nicField.getText().trim();
        String name = nameField.getText().trim();
        String contact = contactField.getText().trim();
        String address = addressField.getText().trim();
        String email = emailField.getText().trim();

        if (nic.isEmpty() || name.isEmpty()
                || contact.isEmpty() || address.isEmpty()
                || email.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields.");
            return;
        }

        _2635763Customer customer =
                new _2635763Customer(
                        0, nic, name, contact, address, email);

        boolean success = customerDAO.registerCustomer(customer);

        if (success) {
            JOptionPane.showMessageDialog(this,
                    "Customer registered successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Customer registration failed.");
        }
    }

    private void clearFields() {
        nicField.setText("");
        nameField.setText("");
        contactField.setText("");
        addressField.setText("");
        emailField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new _2635763CustomerRegistration().setVisible(true);
        });
    }
}
