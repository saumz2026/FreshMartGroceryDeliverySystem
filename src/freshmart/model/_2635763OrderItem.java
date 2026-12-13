
package freshmart.model;

public class _2635763OrderItem {

    private _2635763Product product;
    private int quantity;

    public _2635763OrderItem(_2635763Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public _2635763Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return product.getUnitPrice() * quantity;
    }
}
