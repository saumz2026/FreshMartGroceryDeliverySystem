
package freshmart.patterns;

public class _2635763BasicBill
        implements _2635763BillComponent {

    private double productTotal;

    public _2635763BasicBill(double productTotal) {
        this.productTotal = productTotal;
    }

    @Override
    public double getAmount() {
        return productTotal;
    }

    @Override
    public String getDescription() {
        return "Product Total";
    }
}
