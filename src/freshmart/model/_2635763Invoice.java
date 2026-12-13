
package freshmart.model;

public class _2635763Invoice {

    private int invoiceId;
    private int orderId;
    private double productTotal;
    private double discount;
    private double deliveryFee;
    private double tax;
    private double finalAmount;

    public _2635763Invoice(
            int orderId,
            double productTotal,
            double discount,
            double deliveryFee,
            double tax,
            double finalAmount) {

        this.orderId = orderId;
        this.productTotal = productTotal;
        this.discount = discount;
        this.deliveryFee = deliveryFee;
        this.tax = tax;
        this.finalAmount = finalAmount;
    }

    public int getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getProductTotal() {
        return productTotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getDeliveryFee() {
        return deliveryFee;
    }

    public double getTax() {
        return tax;
    }

    public double getFinalAmount() {
        return finalAmount;
    }
    public void setOrderId(int orderId) {
    this.orderId = orderId;
}
}
