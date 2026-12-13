
package freshmart.patterns;

public interface _2635763OrderState {

    void confirm(_2635763OrderContext order);

    void prepare(_2635763OrderContext order);

    void dispatch(_2635763OrderContext order);

    void deliver(_2635763OrderContext order);

    void cancel(_2635763OrderContext order);

    String getStatus();
}
