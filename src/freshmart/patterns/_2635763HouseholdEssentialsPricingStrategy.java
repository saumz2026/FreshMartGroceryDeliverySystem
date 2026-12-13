
package freshmart.patterns;

public class _2635763HouseholdEssentialsPricingStrategy
        implements _2635763PricingStrategy {

    @Override
    public double getDeliveryFee() {
        return 500.00;
    }

    @Override
    public double getMinimumOrderValue() {
        return 4000.00;
    }

    @Override
    public double getDiscountRate() {
        return 0.10;
    }

    @Override
    public double getTaxRate() {
        return 0.10;
    }
}
