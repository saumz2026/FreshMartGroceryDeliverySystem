
package freshmart.patterns;

public class _2635763DeliveredState
        implements _2635763OrderState {

    @Override
    public void confirm(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order has already been delivered.");
    }

    @Override
    public void prepare(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order has already been delivered.");
    }

    @Override
    public void dispatch(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order has already been delivered.");
    }

    @Override
    public void deliver(_2635763OrderContext order) {
        throw new IllegalStateException(
                "Order has already been delivered.");
    }

    @Override
    public void cancel(_2635763OrderContext order) {
        throw new IllegalStateException(
                "A delivered order cannot be cancelled.");
    }

    @Override
    public String getStatus() {
        return "Delivered";
    }
}
