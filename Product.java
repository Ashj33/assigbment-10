// A product of a shop: its name, its price and how many of it are in stock.
// Products are ordered by name (compareTo), so a TreeMap or a TreeSet of products is in alphabetical order.
public class Product implements Comparable<Product> {
    private String name;    // the name of the product, such as "Milk"
    private double price;   // the price of one item
    private int stock;      // the number of items in stock

    // Constructs a product with the given name, price and stock.
    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // Orders the products alphabetically by name.
    public int compareTo(Product other) {
        return name.compareTo(other.name);
    }

    // Returns the name, the price and the stock, such as Milk: $3.00, 10 in stock
    public String toString() {
        return String.format("%s: $%.2f, %d in stock", name, price, stock);
    }
}
