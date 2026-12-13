
package freshmart.patterns;

public class _2635763PendingState
        implements _2635763OrderState {

    @Override
    public void confirm(_2635763OrderContext order) {
        order.setState(new _2635763ConfirmedState());
    }

    @Override
    public void prepare(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order must be confirmed first.");
    }

    @Override
    public void dispatch(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order must be prepared first.");
    }

    @Override
    public void deliver(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order must be dispatched first.");
    }

    @Override
    public void cancel(_2635763OrderContext order) {
        order.setState(new _2635763CancelledState());
    }

    @Override
    public String getStatus() {
        return "Pending";
    }
}
