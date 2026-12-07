package model;

import java.util.LinkedList;
import java.util.List;

/** Composition: a ShoppingCart HAS-A list of CartItem objects. */
public class ShoppingCart {

    private final List<CartItem> items = new LinkedList<>();

    /** Adds the item. If the product is already in the cart, only the quantity is increased. */
    public void addItem(CartItem item) {
        CartItem existing = findItem(item.getProduct().getProductId());
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + item.getQuantity());
        } else {
            items.add(item);
        }
    }

    public CartItem findItem(int productId) {
        for (CartItem ci : items) {
            if (ci.getProduct().getProductId() == productId) {
                return ci;
            }
        }
        return null;
    }

    public boolean removeItem(int productId) {
        CartItem ci = findItem(productId);
        return ci != null && items.remove(ci);
    }

    /** Total cart value using collection iteration. */
    public double getTotal() {
        double total = 0;
        for (CartItem ci : items) {
            total += ci.getSubtotal();
        }
        return total;
    }

    public List<CartItem> getItems() { return items; }
    public boolean isEmpty() { return items.isEmpty(); }
    public void clear() { items.clear(); }
}
