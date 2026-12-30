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
        System.out.println("Price at Purchase: " + priceAtPurchase);
    }
}