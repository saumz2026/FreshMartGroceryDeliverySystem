
package freshmart.service;

import freshmart.model._2635763DeliveryOrder;
import freshmart.model._2635763Invoice;
import freshmart.patterns.*;

public class _2635763BillingService {

    public _2635763Invoice calculateInvoice(
            _2635763DeliveryOrder order) {

        if (order == null || order.getOrderItems().isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one product.");
        }

        // Get the product total
        double productTotal = order.getProductTotal();

        // Select the pricing strategy
        String category = order.getOrderItems()
                .get(0).getProduct().getCategory();

        _2635763PricingStrategy strategy;

        switch (category.toLowerCase()) {
            case "vegetables":
                strategy = new _2635763VegetablesPricingStrategy();
                break;

            case "fruits":
                strategy = new _2635763FruitsPricingStrategy();
                break;

            case "dairy":
                strategy = new _2635763DairyPricingStrategy();
                break;

            case "household essentials":
                strategy = new _2635763HouseholdEssentialsPricingStrategy();
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid product category.");
        }

        // Check minimum order value
        if (productTotal < strategy.getMinimumOrderValue()) {
            throw new IllegalArgumentException(
                    "Order does not meet the minimum order value.");
        }

        // Calculate category discount for orders over LKR 10,000
        double discount = 0;

        if (productTotal > 10000) {
            discount = productTotal * strategy.getDiscountRate();
        }

        // Calculate delivery fee
        double deliveryFee = strategy.getDeliveryFee();

        // Calculate tax after discount and delivery fee
        double taxableAmount = productTotal - discount + deliveryFee;
        double tax = taxableAmount * strategy.getTaxRate();

        // Apply the Decorator Pattern
        _2635763BillComponent bill =
                new _2635763BasicBill(productTotal);

        bill = new _2635763DiscountDecorator(bill, discount);
        bill = new _2635763DeliveryFeeDecorator(bill, deliveryFee);
        bill = new _2635763TaxDecorator(bill, tax);

        double finalAmount = bill.getAmount();

        // Create invoice
        return new _2635763Invoice(
                order.getOrderId(),
                productTotal,
                discount,
                deliveryFee,
                tax,
                finalAmount
        );
    }
}
