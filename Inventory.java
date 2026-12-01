import java.util.*;

// The inventory of a shop. The products are kept in ONE ArrayList of type Product.
public class Inventory {
    private ArrayList<Product> products;   // every product of the shop

    // Constructs an inventory with no products.
    public Inventory() {
        products = new ArrayList<Product>();
    }

    // Adds a product at the end of the list.
    public void add(Product product) {
        products.add(product);
    }

    // Returns the number of products.
    public int size() {
        return products.size();
    }

    // "Scans" a product: returns the first product with the given name (ignoring upper and lower case),
    // or null if the shop does not sell it.
    public Product find(String name) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;
    }

    // Returns one product per line.
    public String toString() {
        String result = "";
        for (Product product : products) {
            result += "  " + product + "\n";
        }
        return result;
    }
}
