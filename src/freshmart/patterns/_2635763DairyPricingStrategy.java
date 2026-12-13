
package freshmart.patterns;

public class _2635763DairyPricingStrategy
        implements _2635763PricingStrategy {

    @Override
    public double getDeliveryFee() {
        return 400.00;
    }

    @Override
    public double getMinimumOrderValue() {
        return 3000.00;
    }

    @Override
    public double getDiscountRate() {
        return 0.08;
    }

    @Override
    public double getTaxRate() {
        return 0.08;
    }
}
