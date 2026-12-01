import java.util.*;

public class CartMain {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        giveIntro();

        Inventory inventory = buildInventory();
        System.out.println("The inventory of the shop:");
        System.out.print(inventory);
        System.out.println();
        Cart cart = new Cart();

        fillCart(inventory, cart);
        printCart(cart);
        removeItem(inventory, cart, console);
        printCart(cart);

        console.close();
    }

    public static void giveIntro() {
        System.out.println("This program fills a shopping cart with products of a shop.");
        System.out.println("The shop keeps its products in a list, and the cart keeps them in a map.");
        System.out.println();
    }

    // Builds the inventory of the shop with six products.
    public static Inventory buildInventory() {
        Inventory inventory = new Inventory();
        inventory.add(new Product("Milk", 3.00, 10));
        inventory.add(new Product("Bread", 2.50, 8));
        inventory.add(new Product("Apple", 0.50, 20));
        inventory.add(new Product("Cheese", 4.25, 5));
        inventory.add(new Product("Rice", 1.75, 3));
        inventory.add(new Product("Soap", 2.20, 6));
        return inventory;
    }

    // Puts the items in the shopping list (with an array of product names and an array of quantities) into the cart. 
    // A product that the inventory does not find prints "Sorry, we do not sell Pizza." 
    // A product that the cart refuses due to exceeding the stock prints "Sorry, we only have 3 Rice in stock."
    public static void fillCart(Inventory inventory, Cart cart) {
        String[] names = {"Milk", "Bread", "Apple", "Milk", "Pizza", "Rice", "Cheese", "Apple"};
        int[] amounts = {2, 1, 2, 1, 1, 4, 1, 4};
       for (int i = 0; i < names.length; i++) {
            String name = names[i];
            int amount = amounts[i];
            Product product = inventory.find(name);
            if (product == null) {
                System.out.printf("Sorry, we do not sell %s.%n", name);
            } else if (!cart.add(product, amount)) {
                System.out.printf("Sorry, we only have %d %s in stock.%n", product.getStock(), name);
            }
        }
        System.out.println();
    }   

    // Prints the receipt, the number of items and the total price of the cart.
    public static void printCart(Cart cart) {
        System.out.println("Your cart:");
        cart.printReceipt();
        System.out.printf("Total items: %d%n", cart.itemCount());
        System.out.printf("Total price: $%.2f%n", cart.getTotal()); 
        System.out.println();
    }

    // Asks for the name of a product and removes it from the cart. 
    // Prints "Removed 6 Apple." or "There is no Soap in the cart." 
    // Then prints how much milk is in the cart.
    public static void removeItem(Inventory inventory, Cart cart, Scanner console) {
        System.out.print("Remove which item? ");
        String name = console.next();
        Product product = inventory.find(name);
        if (product == null) {
            System.out.printf("There is no %s in the cart.%n", name);
        } else {
            int quantity = cart.remove(product);
            if (quantity == 0) {
                System.out.printf("There is no %s in the cart.%n", name);
            } else {
                System.out.printf("Removed %d %s.%n", quantity, name);
            }
        }
        int milkQuantity = cart.quantityOf(inventory.find("Milk"));
        System.out.printf("There are %d Milk in the cart.%n", milkQuantity);
        System.out.println();
    }
}