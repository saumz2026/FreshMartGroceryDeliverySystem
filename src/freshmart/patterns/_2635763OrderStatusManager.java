
package freshmart.patterns;

import java.util.ArrayList;
import java.util.List;

public class _2635763OrderStatusManager {

    private List<_2635763OrderObserver> observers;

    public _2635763OrderStatusManager() {
        observers = new ArrayList<>();
    }

    public void addObserver(_2635763OrderObserver observer) {
        if (observer != null) {
            observers.add(observer);
        }
    }

    public void removeObserver(_2635763OrderObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(int orderId, String newStatus) {

        for (_2635763OrderObserver observer : observers) {
            observer.update(orderId, newStatus);
        }
    }
}
