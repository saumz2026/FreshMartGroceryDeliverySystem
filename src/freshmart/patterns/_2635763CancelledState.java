
package freshmart.patterns;

public class _2635763CancelledState
        implements _2635763OrderState {

    @Override
    public void confirm(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Cancelled order cannot be confirmed.");
    }

    @Override
    public void prepare(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Cancelled order cannot be prepared.");
    }

    @Override
    public void dispatch(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Cancelled order cannot be dispatched.");
    }

    @Override
    public void deliver(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Cancelled order cannot be delivered.");
    }

    @Override
    public void cancel(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order is already cancelled.");
    }

    @Override
    public String getStatus() {
        return "Cancelled";
    }
}
