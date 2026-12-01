import java.util.*;

// A shopping cart. The cart is a Map<Product, Integer> with products and the quantity chosen by the customer.
public class Cart {
    private Map<Product, Integer> items;   // the cart: product -> quantity, in alphabetical order of the products

    // Constructs an empty cart.
    public Cart() {
        items = new TreeMap<Product, Integer>();
    }

    // Adds the quantity of the product to the cart and returns true.
    // In case the demanded quantity exceeds the stock, do not change the cart and returns false.
    public boolean add(Product product, int quantity) {
        if (quantity > product.getStock()) {
            return false;
        }
        int newQuantity = items.getOrDefault(product, 0) + quantity;
        items.put(product, newQuantity);
        return true;
    }

    // Returns the quantity of the product in the cart, or 0 if the product is not in the cart.
    public int quantityOf(Product product) {
        return items.getOrDefault(product, 0);
    }

    // Removes the product from the cart and returns the quantity that was in the cart, or 0 if it was not there.
    public int remove(Product product) {
        Integer quantity = items.remove(product);
        return (quantity != null) ? quantity : 0;
    }

    // Returns the total number of items in the cart, such as 11 for 6 apples, 3 milk, 1 bread and 1 cheese.
    public int itemCount() {
        int count = 0;
        for (int quantity : items.values()) {
            count += quantity;
        }
        return count;
    }

    // Returns the total price of everything in the cart.
    public double getTotal() {
        double total = 0;
        for (Product product : items.keySet()) {
            int quantity = items.get(product);
            total += quantity * product.getPrice();
        }
        return total;
    }

    // Prints one line per product in alphabetical order: the name, the quantity, the price and the line total.
    public void printReceipt() {
        for (Product product : items.keySet()) {
            int quantity = items.get(product);
            double lineTotal = quantity * product.getPrice();
            System.out.printf("%s: %d @ $%.2f = $%.2f%n", product.getName(), quantity, product.getPrice(), lineTotal);
        }
    }   
}