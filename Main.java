
import java.util.*;
import java.io.*;
import java.nio.file.*;

// ==========================================
// 1. PRODUCT CLASS
// ==========================================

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

    void increaseStock(int amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero!");
            return;
        }

        stockQuantity += amount;
        System.out.println("Stock increased successfully!");
    }

    void decreaseStock(int amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero!");
            return;
        }

        if (stockQuantity < amount) {
            System.out.println("Insufficient stock!");
            return;
        }

        stockQuantity -= amount;
        System.out.println("Stock decreased successfully!");
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.printf("Price: %.2f%n", price);
        System.out.println("Quantity: " + stockQuantity);
        System.out.println("----------------");
    }
}

// ==========================================
// 2. INVENTORY CLASS
// ==========================================

class Inventory {

    List<Product> products = new ArrayList<>();

    void addProduct(Product p) {

        if (getProduct(p.id) != null) {
            System.out.println("Product ID already exists!");
            return;
        }

        products.add(p);
        System.out.println("Product added successfully!");
    }

    void findById(int id) {

        Product p = getProduct(id);

        if (p != null) {
            System.out.println("Product Found:");
            p.display();
        } else {
            System.out.println("Product not found!");
        }
    }

    Product getProduct(int id) {

        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }

        return null;
    }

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

// ==========================================
// 3. ORDER ITEM CLASS
// ==========================================

class OrderItem {

    int productId;
    int quantity;
    double priceAtPurchase;

    OrderItem(int productId, int quantity, double priceAtPurchase) {
        this.productId = productId;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
    }

    void display() {

        System.out.println("Product ID: " + productId);
        System.out.println("Quantity: " + quantity);
        System.out.println("Purchase Price: " + priceAtPurchase);
        System.out.println("Subtotal: " +
                (quantity * priceAtPurchase));
    }
}

// ==========================================
// 4. ORDER CLASS
// ==========================================

class Order {

    enum Status {
        PENDING,
        COMPLETED,
        CANCELLED
    }

    int orderId;
    List<OrderItem> items;
    Status status;

    Order(int orderId, List<OrderItem> items) {

        this.orderId = orderId;
        this.items = new ArrayList<>(items);
        this.status = Status.PENDING;
    }

    // Constructor for loading existing orders
    Order(int orderId, List<OrderItem> items, Status status) {

        this.orderId = orderId;
        this.items = new ArrayList<>(items);
        this.status = status;
    }

    void display() {

        System.out.println("\n========== ORDER DETAILS ==========");
        System.out.println("Order ID: " + orderId);
        System.out.println("Status: " + status);

        double total = 0;

        for (OrderItem item : items) {
            item.display();

            total += item.quantity * item.priceAtPurchase;
            System.out.println("----------------");
        }

        System.out.println("Total Amount: " + total);
        System.out.println("===================================");
    }
}

// ==========================================
// 5. ORDER SERVICE CLASS
// ==========================================

class OrderService {

    Inventory inventory;

    List<Order> orders = new ArrayList<>();

    int nextOrderId = 1;

    OrderService(Inventory inventory, List<Order> savedOrders) {

        this.inventory = inventory;
        this.orders.addAll(savedOrders);

        // Generate the next available order ID
        for (Order order : orders) {
            if (order.orderId >= nextOrderId) {
                nextOrderId = order.orderId + 1;
            }
        }
    }

    void placeOrder(List<OrderItem> items) {

        if (items == null || items.isEmpty()) {
            System.out.println("Order cannot be empty!");
            return;
        }

        // STEP 1: Validate all items

        Map<Integer, Integer> requested = new HashMap<>();

        for (OrderItem item : items) {

            if (item.quantity <= 0) {
                System.out.println("Invalid quantity!");
                return;
            }

            if (item.priceAtPurchase < 0 ||
                    !Double.isFinite(item.priceAtPurchase)) {
                System.out.println("Invalid purchase price!");
                return;
            }

            Product p = inventory.getProduct(item.productId);

            if (p == null) {
                System.out.println(
                    "Product not found: " + item.productId
                );
                return;
            }

            // Aggregate quantities if the same product
            // appears more than once in the order.

            requested.merge(
                item.productId,
                item.quantity,
                Integer::sum
            );
        }

        // Check stock for every product before changing anything

        for (Map.Entry<Integer, Integer> entry : requested.entrySet()) {

            Product p = inventory.getProduct(entry.getKey());

            int requiredQuantity = entry.getValue();

            if (p.stockQuantity < requiredQuantity) {

                System.out.println(
                    "Insufficient stock for: " + p.name
                );

                System.out.println(
                    "Available: " + p.stockQuantity +
                    ", Required: " + requiredQuantity
                );

                System.out.println("Order rejected!");
                return;
            }
        }

        // STEP 2: Reduce stock after all validations pass

        for (Map.Entry<Integer, Integer> entry : requested.entrySet()) {

            Product p = inventory.getProduct(entry.getKey());

            p.stockQuantity -= entry.getValue();
        }

        // STEP 3: Create and store order

        Order order = new Order(nextOrderId++, items);

        orders.add(order);

        System.out.println("\nOrder placed successfully!");
        System.out.println("Order ID: " + order.orderId);
        System.out.println("Order Status: " + order.status);
    }

    // View order history

    void viewOrderHistory() {

        if (orders.isEmpty()) {
            System.out.println("No orders available!");
            return;
        }

        for (Order order : orders) {
            order.display();
        }
    }
}

// ==========================================
// 6. FILE STORAGE CLASS
// ==========================================

class FileStorage {

    private static final String DATA_DIR = "data";

    private static final String PRODUCT_FILE =
            DATA_DIR + "/products.txt";

    private static final String ORDER_FILE =
            DATA_DIR + "/orders.txt";

    // Create directory if it does not exist

    static void createDataDirectory() {

        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            System.out.println(
                "Could not create data directory: " + e.getMessage()
            );
        }
    }

    // ======================================
    // SAVE PRODUCTS
    // ======================================

    static void saveProducts(Inventory inventory) {

        createDataDirectory();

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(PRODUCT_FILE))) {

            for (Product p : inventory.products) {

                String line = p.id + "," +
                        p.name + "," +
                        p.price + "," +
                        p.stockQuantity;

                writer.write(line);
                writer.newLine();
            }

            System.out.println("Products saved successfully!");

        } catch (IOException e) {

            System.out.println(
                "Error saving products: " + e.getMessage()
            );
        }
    }

    // ======================================
    // LOAD PRODUCTS
    // ======================================

    static void loadProducts(Inventory inventory) {

        Path path = Paths.get(PRODUCT_FILE);

        if (!Files.exists(path)) {
            System.out.println("No previous product data found.");
            return;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(PRODUCT_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {

                    String[] data = line.split(",", 4);

                    if (data.length != 4) {
                        throw new IllegalArgumentException(
                            "Invalid product record"
                        );
                    }

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    double price = Double.parseDouble(data[2]);
                    int stock = Integer.parseInt(data[3]);

                    if (id <= 0 || name.isBlank() ||
                            !Double.isFinite(price) || price < 0 ||
                            stock < 0 ||
                            inventory.getProduct(id) != null) {

                        throw new IllegalArgumentException(
                            "Invalid product values"
                        );
                    }

                    inventory.products.add(
                        new Product(id, name, price, stock)
                    );

                } catch (RuntimeException e) {

                    System.out.println(
                        "Skipping invalid product record: " + line
                    );
                }
            }

            System.out.println("Products loaded successfully!");

        } catch (IOException e) {

            System.out.println(
                "Could not load products: " + e.getMessage()
            );
        }
    }

    // ======================================
    // SAVE ORDERS
    // ======================================

    static void saveOrders(OrderService service) {

        createDataDirectory();

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(ORDER_FILE))) {

            for (Order order : service.orders) {

                StringBuilder line = new StringBuilder();

                line.append(order.orderId)
                    .append(",")
                    .append(order.status.name())
                    .append(",");

                for (int i = 0; i < order.items.size(); i++) {

                    OrderItem item = order.items.get(i);

                    if (i > 0) {
                        line.append(";");
                    }

                    line.append(item.productId)
                        .append(":")
                        .append(item.quantity)
                        .append(":")
                        .append(item.priceAtPurchase);
                }

                writer.write(line.toString());
                writer.newLine();
            }

            System.out.println("Orders saved successfully!");

        } catch (IOException e) {

            System.out.println(
                "Error saving orders: " + e.getMessage()
            );
        }
    }

    // ======================================
    // LOAD ORDERS
    // ======================================

    static List<Order> loadOrders() {

        List<Order> orders = new ArrayList<>();

        Path path = Paths.get(ORDER_FILE);

        if (!Files.exists(path)) {
            System.out.println("No previous order data found.");
            return orders;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(ORDER_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {

                    String[] data = line.split(",", 3);

                    if (data.length != 3) {
                        throw new IllegalArgumentException(
                            "Invalid order record"
                        );
                    }

                    int orderId = Integer.parseInt(data[0]);

                    Order.Status status =
                            Order.Status.valueOf(data[1]);

                    List<OrderItem> items = new ArrayList<>();

                    String[] itemData = data[2].split(";");

                    for (String item : itemData) {

                        String[] values = item.split(":", 3);

                        if (values.length != 3) {
                            throw new IllegalArgumentException(
                                "Invalid order item"
                            );
                        }

                        int productId =
                                Integer.parseInt(values[0]);

                        int quantity =
                                Integer.parseInt(values[1]);

                        double price =
                                Double.parseDouble(values[2]);

                        if (productId <= 0 || quantity <= 0 ||
                                !Double.isFinite(price) || price < 0) {
                            throw new IllegalArgumentException(
                                "Invalid order item values"
                            );
                        }

                        items.add(
                            new OrderItem(productId, quantity, price)
                        );
                    }

                    if (orderId <= 0 || items.isEmpty()) {
                        throw new IllegalArgumentException(
                            "Invalid order"
                        );
                    }

                    boolean duplicate = false;

                    for (Order existing : orders) {
                        if (existing.orderId == orderId) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        throw new IllegalArgumentException(
                            "Duplicate order ID"
                        );
                    }

                    orders.add(
                        new Order(orderId, items, status)
                    );

                } catch (RuntimeException e) {

                    System.out.println(
                        "Skipping invalid order record: " + line
                    );
                }
            }

            System.out.println("Orders loaded successfully!");

        } catch (IOException e) {

            System.out.println(
                "Could not load orders: " + e.getMessage()
            );
        }

        return orders;
    }
}

// ==========================================
// 7. MAIN CLASS
// ==========================================

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Inventory inventory = new Inventory();

        // Load saved product data

        FileStorage.loadProducts(inventory);

        // Load saved order history

        List<Order> savedOrders = FileStorage.loadOrders();

        OrderService orderService =
                new OrderService(inventory, savedOrders);

        int choice = 0;

        do {

            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Display Products");
            System.out.println("4. Total Products");
            System.out.println("5. Increase Stock");
            System.out.println("6. Decrease Stock");
            System.out.println("7. Place Order");
            System.out.println("8. View Order History");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                // =================================
                // ADD PRODUCT
                // =================================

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

                    if (id <= 0 || name.isBlank() ||
                            !Double.isFinite(price) || price < 0 ||
                            quantity < 0) {

                        System.out.println("Invalid product details!");
                        break;
                    }

                    Product p =
                            new Product(id, name, price, quantity);

                    inventory.addProduct(p);

                    break;

                // =================================
                // SEARCH PRODUCT
                // =================================

                case 2:

                    System.out.print("Enter Product ID to search: ");

                    int searchId = sc.nextInt();

                    inventory.findById(searchId);

                    break;

                // =================================
                // DISPLAY PRODUCTS
                // =================================

                case 3:

                    inventory.listProducts();

                    break;

                // =================================
                // TOTAL PRODUCTS
                // =================================

                case 4:

                    System.out.println(
                        "Total Products: " +
                        inventory.products.size()
                    );

                    break;

                // =================================
                // INCREASE STOCK
                // =================================

                case 5:

                    System.out.print("Enter Product ID: ");

                    int increaseId = sc.nextInt();

                    Product increaseProduct =
                            inventory.getProduct(increaseId);

                    if (increaseProduct != null) {

                        System.out.print(
                            "Enter amount to increase: "
                        );

                        int amount = sc.nextInt();

                        increaseProduct.increaseStock(amount);

                    } else {

                        System.out.println("Product not found!");
                    }

                    break;

                // =================================
                // DECREASE STOCK
                // =================================

                case 6:

                    System.out.print("Enter Product ID: ");

                    int decreaseId = sc.nextInt();

                    Product decreaseProduct =
                            inventory.getProduct(decreaseId);

                    if (decreaseProduct != null) {

                        System.out.print(
                            "Enter amount to decrease: "
                        );

                        int amount = sc.nextInt();

                        decreaseProduct.decreaseStock(amount);

                    } else {

                        System.out.println("Product not found!");
                    }

                    break;

                // =================================
                // PLACE ORDER
                // =================================

                case 7:

                    System.out.print(
                        "Enter number of different products: "
                    );

                    int count = sc.nextInt();

                    if (count <= 0) {

                        System.out.println("Invalid order quantity!");
                        break;
                    }

                    List<OrderItem> items = new ArrayList<>();

                    boolean validOrder = true;

                    for (int i = 0; i < count; i++) {

                        System.out.print("\nEnter Product ID: ");

                        int productId = sc.nextInt();

                        Product product =
                                inventory.getProduct(productId);

                        if (product == null) {

                            System.out.println("Product not found!");

                            validOrder = false;
                            break;
                        }

                        System.out.print("Enter Quantity: ");

                        int orderQuantity = sc.nextInt();

                        OrderItem item = new OrderItem(
                            productId,
                            orderQuantity,
                            product.price
                        );

                        items.add(item);
                    }

                    if (validOrder) {

                        orderService.placeOrder(items);
                    }

                    break;

                // =================================
                // VIEW ORDER HISTORY
                // =================================

                case 8:

                    orderService.viewOrderHistory();

                    break;

                // =================================
                // EXIT
                // =================================

                case 9:

                    System.out.println(
                        "Saving data before exiting..."
                    );

                    FileStorage.saveProducts(inventory);

                    FileStorage.saveOrders(orderService);

                    System.out.println(
                        "Exiting Inventory Management System..."
                    );

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}
