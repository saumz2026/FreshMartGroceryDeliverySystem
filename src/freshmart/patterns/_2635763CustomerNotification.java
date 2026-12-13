
package freshmart.patterns;

public class _2635763CustomerNotification
        implements _2635763OrderObserver {

    @Override
    public void update(int orderId, String newStatus) {

        System.out.println(
                "Notification: Your order ID "
                + orderId
                + " status has changed to: "
                + newStatus
        );
    }
}
