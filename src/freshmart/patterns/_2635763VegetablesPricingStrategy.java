
package freshmart.patterns;

public class _2635763VegetablesPricingStrategy
        implements _2635763PricingStrategy {

    @Override
    public double getDeliveryFee() {
        return 300.00;
    }

    @Override
    public double getMinimumOrderValue() {
        return 2000.00;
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
