
import java.util.*;

class Product {
    int id;
    String name;
    double price;
    int stockQuantity;

    Product(int id, String name, double price, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    // Increase stock
    void increaseStock(int amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero!");
            return;
        }

        stockQuantity += amount;
        System.out.println("Stock increased successfully!");
    }

    // Decrease stock
    void decreaseStock(int amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero!");
            return;
        }

        if (stockQuantity - amount < 0) {
            System.out.println("Insufficient stock!");
            return;
        }

        stockQuantity -= amount;
        System.out.println("Stock decreased successfully!");
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + String.format("%.2f",price));
        System.out.println("Quantity: " + stockQuantity);
        System.out.println("----------------");
    }
}

class Inventory {

    List<Product> products = new ArrayList<>();

    // Add product
    void addProduct(Product p) {
        if(getProduct(p.id) != null){
            System.out.println("Product Id already exists");
            return;
        }
        products.add(p);
        System.out.println("Product added successfully!");
    }

    // Search product
    void findById(int id) {
        boolean found = false;

        for (Product p : products) {
            if (p.id == id) {
                System.out.println("Product Found:");
                p.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found!");
        }
    }

    // Find and return product
    Product getProduct(int id) {
        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }
        return null;
    }

    // Display all products
    void listProducts() {
        if (products.isEmpty()) {
            System.out.println("Inventory is empty!");
            return;
        }

        for (Product p : products) {
            p.display();
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Inventory inventory = new Inventory();

        int choice;

        do {
            System.out.println("\n===== INVENTORY MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Display Products");
            System.out.println("4. Total Products");
            System.out.println("5. Increase Stock");
            System.out.println("6. Decrease Stock");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Initial Quantity: ");
                    int quantity = sc.nextInt();

                    if (quantity < 0) {
                        System.out.println("Invalid quantity!");
                        break;
                    }

                    Product p = new Product(id, name, price, quantity);

                    inventory.addProduct(p);
                    break;

                case 2:
                    System.out.print("Enter Product ID to search: ");
                    int searchId = sc.nextInt();

                    inventory.findById(searchId);
                    break;

                case 3:
                    inventory.listProducts();
                    break;

                case 4:
                    System.out.println(
                        "Total Products: " + inventory.products.size()
                    );
                    break;

                case 5:
                    System.out.print("Enter Product ID: ");
                    int increaseId = sc.nextInt();

                    Product increaseProduct = inventory.getProduct(increaseId);

                    if (increaseProduct != null) {
                        System.out.print("Enter amount to increase: ");
                        int amount = sc.nextInt();

                        increaseProduct.increaseStock(amount);
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Product ID: ");
                    int decreaseId = sc.nextInt();

                    Product decreaseProduct = inventory.getProduct(decreaseId);

                    if (decreaseProduct != null) {
                        System.out.print("Enter amount to decrease: ");
                        int amount = sc.nextInt();

                        decreaseProduct.decreaseStock(amount);
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 7:
                    System.out.println("Exiting Inventory System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
