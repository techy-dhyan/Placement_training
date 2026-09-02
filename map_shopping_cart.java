import java.util.*;

public class map_shopping_cart {
    static Map<String, Double> cart = new HashMap<>();

    static void addProduct(String name, double price) {
        cart.put(name, price);
    }

    static void removeProduct(String name) {
        cart.remove(name);
    }

    static void searchProduct(String name) {
        if (cart.containsKey(name)) {
            System.out.println(name + " -> ₹" + cart.get(name));
        } else {
            System.out.println("Product not found");
        }
    }

    static void updateProduct(String name, double price) {
        if (cart.containsKey(name)) {
            cart.put(name, price);
        } else {
            System.out.println("Product not found");
        }
    }

    static void displayProducts() {
        for (Map.Entry<String, Double> entry : cart.entrySet()) {
            System.out.println(entry.getKey() + " -> ₹" + entry.getValue());
        }
    }

    static void totalValue() {
        double total = 0;

        for (double price : cart.values()) {
            total += price;
        }

        System.out.println("Total = ₹" + total);
    }

    static void mostExpensive() {
        String product = "";
        double highest = 0;

        for (Map.Entry<String, Double> entry : cart.entrySet()) {
            if (entry.getValue() > highest) {
                highest = entry.getValue();
                product = entry.getKey();
            }
        }

        System.out.println("Most Expensive = " + product);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nShopping Cart");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Search Product");
            System.out.println("4. Update Price");
            System.out.println("5. Display Products");
            System.out.println("6. Total Value");
            System.out.println("7. Most Expensive");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    addProduct(name, price);
                    break;

                case 2:
                    System.out.print("Enter product name: ");
                    name = sc.nextLine();

                    removeProduct(name);
                    break;

                case 3:
                    System.out.print("Enter product name: ");
                    name = sc.nextLine();

                    searchProduct(name);
                    break;

                case 4:
                    System.out.print("Enter product name: ");
                    name = sc.nextLine();

                    System.out.print("Enter new price: ");
                    price = sc.nextDouble();

                    updateProduct(name, price);
                    break;

                case 5:
                    displayProducts();
                    break;

                case 6:
                    totalValue();
                    break;

                case 7:
                    mostExpensive();
                    break;

                case 8:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}