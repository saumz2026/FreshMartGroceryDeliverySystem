
package freshmart.patterns;

import freshmart.database._2635763OrderDAO;

public class _2635763OrderContext {

    private _2635763OrderState state;
    private _2635763OrderStatusManager statusManager;
    private _2635763OrderDAO orderDAO;
    private int orderId;
    private String currentStatus;

    // Used when a new order starts with Pending status
    public _2635763OrderContext(int orderId) {
        this(orderId, "Pending");
    }

    // Used when working with an existing order
    public _2635763OrderContext(int orderId, String initialStatus) {

        this.orderId = orderId;
        this.currentStatus = initialStatus;

        orderDAO = new _2635763OrderDAO();

        statusManager = new _2635763OrderStatusManager();

        statusManager.addObserver(
                new _2635763CustomerNotification()
        );

        state = createState(initialStatus);
    }

    private _2635763OrderState createState(String status) {

        String value = status.replaceAll("\\s+", "")
                              .toLowerCase();

        switch (value) {

            case "pending":
                return new _2635763PendingState();

            case "confirmed":
                return new _2635763ConfirmedState();

            case "preparing":
                return new _2635763PreparingState();

            case "outfordelivery":
                return new _2635763OutForDeliveryState();

            case "delivered":
                return new _2635763DeliveredState();

            case "cancelled":
                return new _2635763CancelledState();

            default:
                throw new IllegalArgumentException(
                        "Unknown order status: " + status
                );
        }
    }

    public void setState(_2635763OrderState newState) {

        String newStatus = newState.getStatus();

        boolean updated = orderDAO.updateOrderStatusIfCurrent(
                orderId,
                currentStatus,
                newStatus
        );

        if (!updated) {
            throw new IllegalStateException(
                    "Order status could not be updated in the database."
            );
        }

        state = newState;
        currentStatus = newStatus;

        statusManager.notifyObservers(
                orderId,
                newStatus
        );
    }

    public _2635763OrderState getState() {
        return state;
    }

    public void confirm() {
        state.confirm(this);
    }

    public void prepare() {
        state.prepare(this);
    }

    public void dispatch() {
        state.dispatch(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void cancel() {
        state.cancel(this);
    }
}
