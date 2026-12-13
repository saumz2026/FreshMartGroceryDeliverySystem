
package freshmart.gui;

import freshmart.database._2635763InvoiceDAO;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class _2635763InvoiceManagement extends JFrame {

    private JTextField orderIdField;
    private JTextArea invoiceArea;
    private JButton viewButton;
    private JButton clearButton;

    private _2635763InvoiceDAO invoiceDAO;

    public _2635763InvoiceManagement() {

        invoiceDAO = new _2635763InvoiceDAO();

        setTitle("FreshMart - Invoice Management");
        setSize(750, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel heading = new JLabel(
                "FRESHMART - CUSTOMER INVOICE",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel searchPanel = new JPanel(new FlowLayout());

        searchPanel.add(new JLabel("Enter Order ID:"));

        orderIdField = new JTextField(10);
        searchPanel.add(orderIdField);

        viewButton = new JButton("View Invoice");
        clearButton = new JButton("Clear");

        searchPanel.add(viewButton);
        searchPanel.add(clearButton);

        invoiceArea = new JTextArea();
        invoiceArea.setEditable(false);
        invoiceArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        invoiceArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(invoiceArea);

        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        viewButton.addActionListener(e -> viewInvoice());

        clearButton.addActionListener(e -> {
            orderIdField.setText("");
            invoiceArea.setText("");
        });
    }

    private void viewInvoice() {

        try {
            int orderId = Integer.parseInt(
                    orderIdField.getText().trim());

            List<String[]> details =
                    invoiceDAO.getInvoiceDetails(orderId);

            if (details.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "No invoice found for this Order ID.");

                invoiceArea.setText("");
                return;
            }

            String[] first = details.get(0);

            StringBuilder invoice = new StringBuilder();

            invoice.append(
                    "================================================\n");
            invoice.append(
                    "                 FRESHMART\n");
            invoice.append(
                    "              GROCERY DELIVERY\n");
            invoice.append(
                    "================================================\n\n");

            invoice.append("Invoice ID       : ")
                    .append(first[0]).append("\n");

            invoice.append("Invoice Date     : ")
                    .append(first[1]).append("\n");

            invoice.append("Order ID         : ")
                    .append(first[2]).append("\n\n");

            invoice.append("---------------- CUSTOMER DETAILS ---------------\n");

            invoice.append("Customer Name    : ")
                    .append(first[3]).append("\n");

            invoice.append("NIC              : ")
                    .append(first[4]).append("\n");

            invoice.append("Contact Number   : ")
                    .append(first[5]).append("\n");

            invoice.append("Delivery Address : ")
                    .append(first[6]).append("\n");

            invoice.append("Email            : ")
                    .append(first[7]).append("\n\n");

            invoice.append("---------------- PRODUCT DETAILS ----------------\n");

            invoice.append(String.format(
                    "%-8s %-17s %-15s %10s %5s\n",
                    "ID", "Product", "Category",
                    "Unit Price", "Qty"));

            invoice.append(
                    "------------------------------------------------\n");

            for (String[] row : details) {

                invoice.append(String.format(
                        "%-8s %-17s %-15s %10s %5s\n",
                        row[8],
                        row[9],
                        row[10],
                        formatAmount(row[11]),
                        row[12]
                ));
            }

            invoice.append(
                    "\n---------------- BILL SUMMARY -------------------\n");

            invoice.append("Product Total     : LKR ")
                    .append(formatAmount(first[13])).append("\n");

            invoice.append("Discount Applied  : LKR ")
                    .append(formatAmount(first[14])).append("\n");

            invoice.append("Delivery Fee      : LKR ")
                    .append(formatAmount(first[15])).append("\n");

            invoice.append("Tax Added         : LKR ")
                    .append(formatAmount(first[16])).append("\n");

            invoice.append(
                    "================================================\n");

            invoice.append("FINAL PAYABLE     : LKR ")
                    .append(formatAmount(first[17])).append("\n");

            invoice.append(
                    "================================================\n");

            invoice.append("\n          Thank you for shopping with us!");

            invoiceArea.setText(invoice.toString());
            invoiceArea.setCaretPosition(0);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid Order ID.");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error displaying invoice: " + e.getMessage());
        }
    }

    private String formatAmount(String amount) {

        return String.format(
                "%,.2f",
                Double.parseDouble(amount));
    }
}
