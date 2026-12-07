class Product {

    int productId;
    String productName;
    double price;
    int quantity;

    public Product(int productId, String productName, double price, int quantity) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    void generateBill() {

        double totalPrice;
        double discount = 0;
        double discountAmount;
        double finalBill;

        totalPrice = price * quantity;

        if (quantity >= 20) {
            discount = 15;
        }
        else if (quantity >= 10) {
            discount = 10;
        }
        else if (quantity >= 5) {
            discount = 5;
        }
        else {
            discount = 0;
        }

        discountAmount = totalPrice * discount / 100;

        finalBill = totalPrice - discountAmount;

        System.out.println("\n----- PRODUCT BILL -----");

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);

        System.out.println("Total Price: " + totalPrice);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Discount Amount: " + discountAmount);
        System.out.println("Final Bill: " + finalBill);

        System.out.println("------------------------");
    }
}

public class ProductBillingSystem {

    public static void main(String args[]) {

        Product p1 = new Product(101, "Laptop", 50000, 2);

        Product p2 = new Product(102, "Mouse", 500, 10);

        Product p3 = new Product(103, "Keyboard", 1000, 20);

        p1.generateBill();
        p2.generateBill();
        p3.generateBill();
    }
}