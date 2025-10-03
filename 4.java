import java.util.*;

// Custom Exception for Product Not Found
class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

public class ProductDiscountDemo {
    private HashMap<String, Double> productMap = new HashMap<>();

    // Add product
    public void addProduct(String productId, double price) {
        productMap.put(productId, price);
    }

    // Apply discount
    public void applyDiscount(String productId, double percentage) 
            throws ProductNotFoundException, IllegalArgumentException {
        
        if (!productMap.containsKey(productId)) {
            throw new ProductNotFoundException("Product ID not found!");
        }
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Discount percentage must be between 0 and 100!");
        }

        double oldPrice = productMap.get(productId);
        double newPrice = oldPrice - (oldPrice * percentage / 100);
        productMap.put(productId, newPrice);

        System.out.println("New price for " + productId + ": $" + newPrice);
    }

    // Display all products
    public void displayProducts() {
        System.out.println("Product List: " + productMap);
    }

    // Main
    public static void main(String[] args) {
        ProductDiscountDemo demo = new ProductDiscountDemo();
        System.out.println("Adding products: P001=$50.0, P002=$100.0");
        demo.addProduct("P001", 50.0);
        demo.addProduct("P002", 100.0);

        try {
            System.out.println("Applying 20% discount to P001...");
            demo.applyDiscount("P001", 20);
            
            System.out.println("Applying 150% discount to P002...");
            demo.applyDiscount("P002", 150);

        } catch (ProductNotFoundException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            System.out.println("Applying discount to P999...");
            demo.applyDiscount("P999", 10);
        } catch (ProductNotFoundException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
