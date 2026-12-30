# Products and Stock in the Console

## 📌 Project Overview

This Project is a Java-based console application developed as part of **Week 1 of the SkillMe Java / Spring Boot Internship**.

The application manages a product catalog and tracks stock quantities using Object-Oriented Programming (OOP) concepts and Java Collections.

It allows users to add products, search for products, view inventory details, check the total number of products, and increase or decrease stock quantities.

## 🎯 Objectives

- Understand classes, objects, constructors and methods.
- Implement Object-Oriented Programming principles.
- Use `ArrayList` to store and manage product records.
- Perform product searching using product IDs.
- Implement stock management with validation.
- Build an interactive menu-driven Java console application.

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- ArrayList
- Scanner
- VS Code
- Git and GitHub

## ✨ Features

1. **Add Product:** Add a product with ID, name, price and initial stock quantity.
2. **Duplicate ID Prevention:** Prevents adding products with an existing product ID.
3. **Search Product:** Search for a product using its unique ID.
4. **Display Products:** View all products available in the inventory.
5. **Total Products:** Display the total number of products.
6. **Increase Stock:** Increase the stock quantity of an existing product.
7. **Decrease Stock:** Decrease stock while preventing negative quantities.
8. **Input Validation:** Reject invalid stock amounts and negative initial quantities.
9. **Menu-Driven Interface:** Continuously displays options until the user chooses to exit.

## 📂 Project Structure

```text
WEEK-1/
│
├── Main.java
└── README.md
```

The `Main.java` file contains the following classes:

- **Product:** Stores product details and handles stock operations.
- **Inventory:** Manages the product collection, searching and displaying products.
- **Main:** Handles user input and menu-driven operations.

## ▶️ How to Run

### Prerequisites

- Install Java JDK.
- Install Visual Studio Code or use any Java-supported IDE.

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

## 📋 Application Menu

```text
===== INVENTORY MENU =====
1. Add Product
2. Search Product
3. Display Products
4. Total Products
5. Increase Stock
6. Decrease Stock
7. Exit

Enter your choice:
```

## 🧪 Sample Execution

```text
Enter your choice: 1

Enter Product ID: 101
Enter Product Name: Laptop
Enter Product Price: 50000
Enter Initial Quantity: 10

Product added successfully!
```

**Increasing stock:**

```text
Enter Product ID: 101
Enter amount to increase: 5

Stock increased successfully!
```

**Decreasing stock below available quantity:**

```text
Enter Product ID: 101
Enter amount to decrease: 20

Insufficient stock!
```

## 📚 Concepts Learned

- Classes and Objects
- Constructors
- Instance Variables and Methods
- Encapsulation fundamentals
- ArrayList and Java Collections
- Enhanced For Loop
- Conditional Statements
- Switch Statements
- Scanner for User Input
- Data Validation
- Basic Inventory Management

## 🚀 Future Enhancements

- Store product information permanently using file handling.
- Add product update and delete functionality.
- Implement sorting and filtering of products.
- Develop a Spring Boot REST API for inventory management.

## 👩‍💻 Author

**Nihaarika Tholu**

Java Developer Intern – SkillMe

- GitHub: [nihaarikatholu28-gif](https://github.com/nihaarikatholu28-gif)
- LinkedIn: [Nihaarika Tholu](https://www.linkedin.com/in/nihaarika-tholu-b9186129b/)

---

*Developed as part of the SkillMe Java / Spring Boot Internship – Week 1.*
