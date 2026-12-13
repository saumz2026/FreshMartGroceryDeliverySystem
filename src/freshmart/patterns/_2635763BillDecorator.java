
package freshmart.patterns;

public abstract class _2635763BillDecorator
        implements _2635763BillComponent {

    protected _2635763BillComponent bill;

    public _2635763BillDecorator(_2635763BillComponent bill) {
        this.bill = bill;
    }

    @Override
    public double getAmount() {
        return bill.getAmount();
    }

    @Override
    public String getDescription() {
        return bill.getDescription();
    }
}
