
package freshmart.model;

import java.util.ArrayList;
import java.util.List;

public class _2635763DeliveryOrder {

    private int orderId;
    private _2635763Customer customer;
    private String deliveryDate;
    private String timeSlot;
    private String orderStatus;

    private List<_2635763OrderItem> orderItems;

    public _2635763DeliveryOrder() {
        orderItems = new ArrayList<>();
        orderStatus = "Pending";
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public _2635763Customer getCustomer() {
        return customer;
    }

    public void setCustomer(_2635763Customer customer) {
        this.customer = customer;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public List<_2635763OrderItem> getOrderItems() {
        return orderItems;
    }

    public void addOrderItem(_2635763OrderItem item) {
        if (item != null) {
            orderItems.add(item);
        }
    }

    public double getProductTotal() {
        double total = 0;

        for (_2635763OrderItem item : orderItems) {
            total += item.getSubtotal();
        }

        return total;
    }
}
