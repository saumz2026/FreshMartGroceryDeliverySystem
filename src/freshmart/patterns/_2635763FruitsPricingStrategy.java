
package freshmart.patterns;

public class _2635763FruitsPricingStrategy
        implements _2635763PricingStrategy {

    @Override
    public double getDeliveryFee() {
        return 350.00;
    }

    @Override
    public double getMinimumOrderValue() {
        return 2500.00;
    }

    @Override
    public double getDiscountRate() {
        return 0.05;
    }

    @Override
    public double getTaxRate() {
        return 0.05;
    }
}
