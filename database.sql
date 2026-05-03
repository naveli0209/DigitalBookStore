-- Create Database
CREATE DATABASE IF NOT EXISTS digital_book_store;
USE digital_book_store;

-- USERS TABLE
CREATE TABLE users (
id INT AUTO_INCREMENT PRIMARY KEY,
name VARCHAR(100) NOT NULL,
email VARCHAR(100) UNIQUE NOT NULL,
password VARCHAR(100) NOT NULL,
wallet_balance DOUBLE DEFAULT 1000,
role VARCHAR(20) DEFAULT 'USER'
);

-- Insert Default Admin
INSERT INTO users (name, email, password, wallet_balance, role)
VALUES ('Admin', '[admin@gmail.com](mailto:admin@gmail.com)', 'admin123', 1000, 'ADMIN');

-- BOOKS TABLE
CREATE TABLE books (
id INT AUTO_INCREMENT PRIMARY KEY,
title VARCHAR(200) NOT NULL,
author VARCHAR(100) NOT NULL,
price DOUBLE NOT NULL,
pdf_path VARCHAR(255),
image_path VARCHAR(255)
);

-- ORDERS TABLE
CREATE TABLE orders (
id INT AUTO_INCREMENT PRIMARY KEY,
user_id INT,
book_id INT,
purchase_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

```
FOREIGN KEY (user_id) REFERENCES users(id),
FOREIGN KEY (book_id) REFERENCES books(id)
```

);

