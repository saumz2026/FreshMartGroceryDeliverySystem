
package freshmart.gui;

import javax.swing.*;
import java.awt.*;

public class _2635763MainDashboard extends JFrame {

    public _2635763MainDashboard() {

        setTitle("FreshMart - Grocery Delivery System");
        setSize(750, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("FreshMart", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 36));

        JLabel subtitle = new JLabel(
                "Grocery Delivery and Inventory Management System",
                SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        headingPanel.add(title);
        headingPanel.add(subtitle);

        mainPanel.add(headingPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 20, 20));

        JButton registrationButton =
                new JButton("Customer Registration");

        JButton customerButton =
                new JButton("Customer Management");

        JButton productButton =
                new JButton("Product Management");

        JButton orderButton =
                new JButton("Order Management");

        JButton historyButton =
                new JButton("Customer Order History");

        JButton statusButton =
                new JButton("Order Status Management");

        JButton invoiceButton =
                new JButton("Invoice Management");

        JButton exitButton =
                new JButton("Exit Application");

        Font buttonFont = new Font("Arial", Font.BOLD, 16);

        JButton[] buttons = {
            registrationButton,
            customerButton,
            productButton,
            orderButton,
            historyButton,
            statusButton,
            invoiceButton,
            exitButton
        };

        for (JButton button : buttons) {
            button.setFont(buttonFont);
            button.setFocusPainted(false);
            button.setPreferredSize(new Dimension(250, 75));
            buttonPanel.add(button);
        }

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        registrationButton.addActionListener(e ->
                new _2635763CustomerRegistration().setVisible(true));

        customerButton.addActionListener(e ->
                new _2635763CustomerManagement().setVisible(true));

        productButton.addActionListener(e ->
                new _2635763ProductManagement().setVisible(true));

        orderButton.addActionListener(e ->
                new _2635763OrderManagement().setVisible(true));

        historyButton.addActionListener(e ->
                new _2635763OrderHistory().setVisible(true));

        statusButton.addActionListener(e ->
                new _2635763OrderStatusManagement().setVisible(true));

        invoiceButton.addActionListener(e ->
                new _2635763InvoiceManagement().setVisible(true));

        exitButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit?",
                    "Exit FreshMart",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        add(mainPanel);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new _2635763MainDashboard().setVisible(true);
        });
    }
}
