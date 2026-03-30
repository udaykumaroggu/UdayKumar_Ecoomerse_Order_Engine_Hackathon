# Distributed E-Commerce Order Engine Hackathon

## Project Overview

This project is a **console-based Java application** that simulates a **distributed e-commerce backend order processing engine** similar to platforms like Amazon, Flipkart, and Meesho.

The system is designed to handle real-world backend scenarios such as:

* Product and inventory management
* Multi-user cart handling
* Real-time stock reservation
* Overselling prevention
* Payment success and failure simulation
* Transaction rollback
* Order lifecycle management
* Audit logging
* Low stock alerts

The main goal of this project is to ensure **data consistency, fault tolerance, and safe recovery during failures**.

---

## Features Implemented

### Product Management

* Add new products
* Prevent duplicate product IDs
* Update stock
* View all available products

### Cart System

* Separate cart for each user
* Add products to cart
* View cart items
* Automatic stock reservation

### Stock Reservation

* Reserves stock when item is added to cart
* Restores stock when order fails

### Order Placement

* Validate cart before placing order
* Calculate total amount
* Create order with unique order ID
* Clear cart after successful order

### Payment Simulation

* Random success / failure
* Rollback if payment fails

### Transaction Rollback

If payment fails:

* Order marked as FAILED
* Reserved stock restored
* Cart remains safe

### Inventory Alerts

* Shows products with low stock

### Audit Logging

Maintains immutable logs like:

* user added product
* order created
* payment status

---

## Assumptions

The following assumptions are made for this project:

* Data is stored **in-memory using Java collections**
* No external database is used
* Payment success is simulated randomly
* Single console session execution
* User ID is currently hardcoded as `USER_1`
* Low stock threshold is set to **less than 3**
* Product IDs must be unique

---

## How to Run

### Step 1: Clone Repository

```bash
git clone <your-github-repository-url>
```

### Step 2: Open Project

Open the project in:

* Eclipse
* IntelliJ IDEA
* Spring Tool Suite (STS)

### Step 3: Run Main Class

Run the `Main.java` file.

### Step 4: Use Console Menu

Example menu:

```text
1 Add Product
2 View Products
3 Add to Cart
4 View Cart
5 Place Order
6 View Orders
7 Low Stock Alert
8 View Logs
0 Exit
```

---

## Sample Output

```text
1 Add Product
2 View Products
3 Add to Cart
4 View Cart
5 Place Order
6 View Orders
7 Low Stock Alert
8 View Logs
0 Exit

Enter choice: 1
ID: 101
Name: Laptop
Price: 50000
Stock: 5

Product added successfully

Enter choice: 3
Product ID: 101
Qty: 2

Added to cart successfully

Enter choice: 5
Order placed successfully

Order ID: 4f2a7b3d
Status: PAID
Total: ₹100000
```

---

## Technologies Used

* Java
* OOP Concepts
* Collections Framework
* Exception Handling
* UUID
* Multi-module service design

---

## Future Enhancements

* Database integration using MySQL
* Multi-threaded concurrency simulation
* Coupon and discount engine
* Fraud detection module
* Event queue simulation
* Microservice architecture using Spring Boot
