package model;

/** One line in the shopping cart: a product and the selected quantity. */
public class CartItem {

    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-26s %10.2f %5d %12.2f",
                product.getProductId(), product.getProductName(),
                product.getPrice(), quantity, getSubtotal());
    }
}
