E-Commerce Product Management System (JDBC)
Overview

The E-Commerce Product Management System is a Java-based application developed using JDBC (Java Database Connectivity) to manage product details in an online store. It allows users to add, update, delete, and view products efficiently.

This project is built for learning and practicing Java, JDBC, and database operations in an e-commerce context.

Features
Add new products
View all products
Update product details
Delete products
Search product by ID or name
Manage product price and stock
Simple console-based interface

Technologies Used

Java
JDBC (Java Database Connectivity)
MySQL Database
IDE (Eclipse / IntelliJ IDEA / VS Code)
Project Structure
Ecommerce-Product-Management/
│
├── src/
│   ├── Main.java
│   ├── Product.java
│   ├── ProductDAO.java
│   └── DBConnection.java
│
├── lib/
│   └── mysql-connector-j.jar
│
└── README.md
Database Setup
Install MySQL and open MySQL Workbench or terminal.
Create database:
CREATE DATABASE ecommerce_db;
USE ecommerce_db;
Create table:
CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    category VARCHAR(100),
    price DOUBLE,
    stock INT
);
JDBC Configuration

Update your database credentials inside DBConnection.java:

String url = "jdbc:mysql://localhost:3306/ecommerce_db";
String user = "root";
String password = "your_password";
How to Run
Clone the repository:
git clone https://github.com/your-username/ecommerce-product-management.git
Open the project in your IDE.
Add MySQL Connector JAR file to the project.
Run Main.java.

Sample Operations

Add Product
View Products
Update Product
Delete Product
Search Product
Learning Outcomes
Understanding JDBC connectivity
Performing CRUD operations
Managing product inventory
Building real-world e-commerce backend logic
