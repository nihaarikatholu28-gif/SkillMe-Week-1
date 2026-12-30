# Orders and File Storage

## 📌 Project Overview

This is a Java-based console application developed as part of **Week 2 of the SkillMe Java / Spring Boot Internship**.

The project extends the Week 1 Inventory Management System by introducing order processing and file handling. It allows users to manage products, place orders, validate product availability, track order history, and store product and order information permanently using file handling.

The application follows Object-Oriented Programming (OOP) principles and uses Java Collections to manage products and orders.

## 🎯 Objectives

- Understand and implement classes, objects, constructors, and methods.
- Apply OOP principles in a practical Java application.
- Use Java Collections to manage product and order records.
- Implement order processing and stock validation.
- Prevent orders when requested quantities exceed available stock.
- Use `BufferedReader` and `BufferedWriter` for file handling.
- Store and retrieve product and order information from text files.
- Maintain order history even after restarting the application.

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- ArrayList
- HashMap
- Scanner
- File Handling
- BufferedReader
- BufferedWriter
- VS Code
- Git and GitHub

## ✨ Features

1. **Add Product:** Add products with ID, name, price, and initial stock quantity.
2. **Duplicate ID Prevention:** Prevent adding products with existing product IDs.
3. **Search Product:** Search for products using their unique IDs.
4. **Display Products:** View all products and their available stock.
5. **Total Products:** Display the total number of products.
6. **Increase Stock:** Increase the quantity of an existing product.
7. **Decrease Stock:** Decrease stock while preventing negative quantities.
8. **Place Order:** Create orders containing one or more products.
9. **Stock Validation:** Check product availability before processing an order.
10. **Order Management:** Generate unique order IDs and maintain order statuses.
11. **Order History:** Display previously placed orders with product details and total amounts.
12. **File Storage:** Save product and order information in text files.
13. **Data Persistence:** Load saved information automatically when the application restarts.
14. **Order Validation:** Reject invalid orders without deducting stock or creating an order.

## 📂 Project Structure

```text
WEEK-2/
│
├── Main.java
├── README.md
│
└── data/
    ├── products.txt
    └── orders.txt
```

The `Main.java` file contains the following classes:

- **Product:** Stores product information and handles stock operations.
- **Inventory:** Manages product records and inventory operations.
- **OrderItem:** Stores individual product details within an order, including quantity and purchase price.
- **Order:** Maintains order information, order items, and order status.
- **OrderService:** Handles order creation, stock validation, stock deduction, and order history.
- **FileStorage:** Handles saving and loading product and order information using file handling.
- **Main:** Provides the menu-driven interface and handles user interactions.

*Note: The `data` directory and its text files are created automatically when the application saves its data.*

## ▶️ How to Run

### Prerequisites

- Install Java JDK.
- Install Visual Studio Code or any Java-supported IDE.
- Install Git if you want to clone the repository.

### Steps

1. Clone the repository:

```bash
git clone https://github.com/nihaarikatholu28-gif/SkillMe-Week-1.git
```

2. Navigate to the project directory:

```bash
cd SkillMe-Week-1
```

3. Compile the Java program:

```bash
javac Main.java
```

4. Run the application:

```bash
java Main
```

5. Select the required operation from the menu.

6. Choose option 9 to save product and order data before exiting.

## 📋 Application Menu

```text
===== INVENTORY MANAGEMENT SYSTEM =====

1. Add Product
2. Search Product
3. Display Products
4. Total Products
5. Increase Stock
6. Decrease Stock
7. Place Order
8. View Order History
9. Exit

Enter your choice:
```

## 🧪 Sample Execution

### Adding a Product

```text
Enter Product ID: 103
Enter Product Name: Keyboard
Enter Product Price: 20000
Enter Initial Quantity: 5

Product added successfully!
```

### Placing an Order

```text
Enter number of different products: 1

Enter Product ID: 103
Enter Quantity: 4

Order placed successfully!
Order ID: 1
Order Status: PENDING
```

### Insufficient Stock Validation

```text
Enter Product ID: 103
Enter Quantity: 7

Insufficient stock for: Keyboard
Available: 1, Required: 7
Order rejected!
```

### Viewing Order History

```text
========== ORDER DETAILS ==========

Order ID: 1
Status: PENDING
Product ID: 103
Quantity: 4
Purchase Price: 20000.0
Subtotal: 80000.0

Total Amount: 80000.0
===================================
```

### File Persistence

Product and order information are stored in separate text files:

- `products.txt` – Stores product IDs, names, prices, and stock quantities.
- `orders.txt` – Stores order IDs, statuses, product IDs, quantities, and purchase prices.

When the application starts again, previously saved product and order information is loaded automatically.

## 📚 Concepts Learned

- Classes and Objects
- Constructors and Methods
- Encapsulation
- Java Collections Framework
- ArrayList
- HashMap
- Enum
- Object-Oriented Programming
- Order Processing
- Data Validation
- Exception Handling
- File Handling
- BufferedReader and BufferedWriter
- Data Persistence
- Git and GitHub

## 🚀 Future Enhancements

- Implement order cancellation and stock restoration.
- Add product update and delete functionality.
- Implement more advanced order status management.
- Integrate a database such as MySQL or PostgreSQL.
- Develop a Spring Boot REST API for inventory and order management.
- Build a frontend interface for the inventory management system.

## 👩‍💻 Author

**Nihaarika Tholu**

Java Developer Intern – SkillMe

- GitHub: [nihaarikatholu28-gif](https://github.com/nihaarikatholu28-gif)
- LinkedIn: [Nihaarika Tholu](https://www.linkedin.com/in/nihaarikatholu-b9186129b/)

---

*Developed as part of the SkillMe Java / Spring Boot Internship – Week 2.*
