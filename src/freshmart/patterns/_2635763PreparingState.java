
package freshmart.patterns;

public class _2635763PreparingState
        implements _2635763OrderState {

    @Override
    public void confirm(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order is already confirmed.");
    }

    @Override
    public void prepare(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order is already being prepared.");
    }

    @Override
    public void dispatch(_2635763OrderContext order) {
        order.setState(new _2635763OutForDeliveryState());
    }

    @Override
    public void deliver(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order must be out for delivery first.");
    }

    @Override
    public void cancel(_2635763OrderContext order) {
        order.setState(new _2635763CancelledState());
    }

    @Override
    public String getStatus() {
        return "Preparing";
    }
}
