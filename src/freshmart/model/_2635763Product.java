package freshmart.model;

public class _2635763Product {

    private int productId;
    private String productName;
    private String category;
    private double unitPrice;
    private int stockQuantity;
    private String status;

    public _2635763Product(int productId,
                           String productName,
                           String category,
                           double unitPrice,
                           int stockQuantity,
                           String status) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.status = status;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public String getStatus() {
        return status;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    @Override
public String toString() {
    return productName + " - LKR " + unitPrice
            + " (Stock: " + stockQuantity + ")";
}
}