import java.util.*;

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
        this.status = Status.COMPLETED;
    }

    void display() {

        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Status: " + status);

        for (OrderItem item : items) {
            item.display();
        }
    }
}