
package freshmart.patterns;

public class _2635763DeliveryFeeDecorator
        extends _2635763BillDecorator {

    private double deliveryFee;

    public _2635763DeliveryFeeDecorator(
            _2635763BillComponent bill,
            double deliveryFee) {

        super(bill);

        if (deliveryFee < 0) {
            throw new IllegalArgumentException(
                    "Delivery fee cannot be negative.");
        }

        this.deliveryFee = deliveryFee;
    }

    @Override
    public double getAmount() {
        return bill.getAmount() + deliveryFee;
    }

    @Override
    public String getDescription() {
        return bill.getDescription()
                + " + Delivery Fee: LKR "
                + deliveryFee;
    }
}
