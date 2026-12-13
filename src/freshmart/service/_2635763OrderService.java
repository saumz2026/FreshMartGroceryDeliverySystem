
package freshmart.service;

import freshmart.model._2635763Customer;
import freshmart.model._2635763OrderItem;
import freshmart.model._2635763DeliveryOrder;
import freshmart.model._2635763Invoice;

import freshmart.database._2635763OrderDAO;
import freshmart.database._2635763ProductDAO;
import freshmart.database._2635763InvoiceDAO;

import freshmart.patterns._2635763DeliveryOrderBuilder;

import java.time.LocalDate;

public class _2635763OrderService {

    private _2635763OrderDAO orderDAO;
    private _2635763ProductDAO productDAO;
    private _2635763InvoiceDAO invoiceDAO;
    private _2635763BillingService billingService;

    public _2635763OrderService() {
        orderDAO = new _2635763OrderDAO();
        productDAO = new _2635763ProductDAO();
        invoiceDAO = new _2635763InvoiceDAO();
        billingService = new _2635763BillingService();
    }

    public boolean placeOrder(
            _2635763Customer customer,
            String deliveryDate,
            String timeSlot,
            _2635763OrderItem item) {

        try {
            if (customer == null || item == null
                    || item.getProduct() == null
                    || item.getQuantity() <= 0) {

                System.out.println("Invalid order details.");
                return false;
            }

            LocalDate selectedDate = LocalDate.parse(deliveryDate);

            if (!selectedDate.isAfter(LocalDate.now())) {
                System.out.println(
                        "Delivery date must be in the future.");
                return false;
            }

            if (timeSlot == null || timeSlot.trim().isEmpty()) {
                System.out.println(
                        "Please select a delivery time slot.");
                return false;
            }

            int productId = item.getProduct().getProductId();
            int quantity = item.getQuantity();

            if (!productDAO.checkStock(productId, quantity)) {
                System.out.println("Insufficient stock available.");
                return false;
            }

            _2635763DeliveryOrderBuilder builder =
                    new _2635763DeliveryOrderBuilder();

            _2635763DeliveryOrder order = builder
                    .setCustomer(customer)
                    .setDeliveryDate(deliveryDate)
                    .setTimeSlot(timeSlot)
                    .addItem(item)
                    .build();

            _2635763Invoice invoice =
                    billingService.calculateInvoice(order);

            boolean orderSaved = orderDAO.saveOrder(order);

            if (!orderSaved) {
                System.out.println("Could not save the order.");
                return false;
            }

            invoice.setOrderId(order.getOrderId());

            boolean amountsUpdated =
                    orderDAO.updateOrderAmounts(
                            order.getOrderId(), invoice);

            if (!amountsUpdated) {
                System.out.println(
                        "Could not update order billing details.");
                return false;
            }

            boolean invoiceSaved = invoiceDAO.saveInvoice(invoice);

            if (!invoiceSaved) {
                System.out.println(
                        "Invoice could not be saved.");
                return false;
            }

            boolean stockReduced =
                    productDAO.reduceStock(productId, quantity);

            if (!stockReduced) {
                System.out.println(
                        "Warning: Stock could not be updated.");
                return false;
            }

            System.out.println("Order placed successfully!");
            System.out.println(
                    "Order ID: " + order.getOrderId());
            System.out.println(
                    "Final Amount: LKR " + invoice.getFinalAmount());

            return true;

        } catch (Exception e) {
            System.out.println(
                    "Order processing failed: " + e.getMessage());
            return false;
        }
    }
}
