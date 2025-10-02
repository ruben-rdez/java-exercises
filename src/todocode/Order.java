package todocode;

public class Order {
    private String product;
    private int quantity;
    private double unitPrice;

    public Order(String product, int quantity, double unitPrice) {
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }

    public double getTotalPrice() {
        return quantity * unitPrice;
    }
}
