import java.util.*;

class OrderService {

    Inventory inventory;
    List<Order> orders = new ArrayList<>();
    int nextOrderId = 1;

    OrderService(Inventory inventory) {
        this.inventory = inventory;
    }

    void placeOrder(List<OrderItem> items) {

        // STEP 1: Validate all items

        for (OrderItem item : items) {

            Product p = inventory.getProduct(item.productId);

            if (p == null) {
                System.out.println("Product not found: " + item.productId);
                return;
            }

            if (item.quantity <= 0) {
                System.out.println("Invalid quantity!");
                return;
            }

            if (p.stockQuantity < item.quantity) {
                System.out.println(
                    "Insufficient stock for: " + p.name
                );
                return;
            }
        }

        // STEP 2: Reduce stock only after validation

        for (OrderItem item : items) {

            Product p = inventory.getProduct(item.productId);

            p.stockQuantity -= item.quantity;
        }

        // STEP 3: Create order

        Order order = new Order(nextOrderId++, items);

        orders.add(order);

        System.out.println("Order placed successfully!");
        System.out.println("Order ID: " + order.orderId);
    }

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