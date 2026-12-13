
package freshmart.patterns;

public class _2635763TaxDecorator
        extends _2635763BillDecorator {

    private double taxAmount;

    public _2635763TaxDecorator(
            _2635763BillComponent bill,
            double taxAmount) {

        super(bill);

        if (taxAmount < 0) {
            throw new IllegalArgumentException(
                    "Tax cannot be negative.");
        }

        this.taxAmount = taxAmount;
    }

    @Override
    public double getAmount() {
        return bill.getAmount() + taxAmount;
    }

    @Override
    public String getDescription() {
        return bill.getDescription()
                + " + Tax: LKR "
                + taxAmount;
    }
}
