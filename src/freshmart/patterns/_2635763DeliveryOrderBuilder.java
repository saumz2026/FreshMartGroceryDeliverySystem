
package freshmart.patterns;

import freshmart.model._2635763Customer;
import freshmart.model._2635763DeliveryOrder;
import freshmart.model._2635763OrderItem;

public class _2635763DeliveryOrderBuilder {

    private _2635763DeliveryOrder order;

    public _2635763DeliveryOrderBuilder() {
        order = new _2635763DeliveryOrder();
    }

    public _2635763DeliveryOrderBuilder setCustomer(
            _2635763Customer customer) {
        order.setCustomer(customer);
        return this;
    }

    public _2635763DeliveryOrderBuilder setDeliveryDate(
            String deliveryDate) {
        order.setDeliveryDate(deliveryDate);
        return this;
    }

    public _2635763DeliveryOrderBuilder setTimeSlot(
            String timeSlot) {
        order.setTimeSlot(timeSlot);
        return this;
    }

    public _2635763DeliveryOrderBuilder addItem(
            _2635763OrderItem item) {
        order.addOrderItem(item);
        return this;
    }

    public _2635763DeliveryOrder build() {

        if (order.getCustomer() == null) {
            throw new IllegalStateException(
                    "Customer information is required.");
        }

        if (order.getDeliveryDate() == null
                || order.getDeliveryDate().isBlank()) {
            throw new IllegalStateException(
                    "Delivery date is required.");
        }

        if (order.getTimeSlot() == null
                || order.getTimeSlot().isBlank()) {
            throw new IllegalStateException(
                    "Delivery time slot is required.");
        }

        if (order.getOrderItems().isEmpty()) {
            throw new IllegalStateException(
                    "At least one product is required.");
        }

        return order;
    }
}
