
package freshmart.patterns;

public class _2635763DiscountDecorator
        extends _2635763BillDecorator {

    private double discountAmount;

    public _2635763DiscountDecorator(
            _2635763BillComponent bill,
            double discountAmount) {

        super(bill);

        if (discountAmount < 0
                || discountAmount > bill.getAmount()) {
            throw new IllegalArgumentException(
                    "Invalid discount amount.");
        }

        this.discountAmount = discountAmount;
    }

    @Override
    public double getAmount() {
        return bill.getAmount() - discountAmount;
    }

    @Override
    public String getDescription() {
        return bill.getDescription()
                + " - Discount: LKR "
                + discountAmount;
    }
}
