
package freshmart.patterns;

public class _2635763OutForDeliveryState
        implements _2635763OrderState {

    @Override
    public void confirm(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order is already out for delivery.");
    }

    @Override
    public void prepare(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order is already out for delivery.");
    }

    @Override
    public void dispatch(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order is already dispatched.");
    }

    @Override
    public void deliver(_2635763OrderContext order) {
        order.setState(new _2635763DeliveredState());
    }

    @Override
    public void cancel(_2635763OrderContext order) {
        throw new IllegalStateException(
                "An order cannot be cancelled after it is out for delivery.");
    }

    @Override
    public String getStatus() {
        return "Out for Delivery";
    }
}
