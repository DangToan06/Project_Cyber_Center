DROP DATABASE IF EXISTS Cyber_Center_Management_System_db;
CREATE DATABASE Cyber_Center_Management_System_db;

USE Cyber_Center_Management_System_db;

CREATE TABLE users (
                       user_id INT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(255) UNIQUE NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       full_name VARCHAR(255) NOT NULL,
                       phone VARCHAR(20),
                       balance DECIMAL(10, 2) DEFAULT 0.00,
                       role ENUM('ADMIN', 'STAFF', 'CUSTOMER') DEFAULT 'CUSTOMER'
);

CREATE TABLE pc_zones (
                          zone_id INT AUTO_INCREMENT PRIMARY KEY,
                          zone_name VARCHAR(255) NOT NULL,
                          price_per_hour DECIMAL(10, 2) NOT NULL
);

CREATE TABLE pcs (
                     pc_id INT AUTO_INCREMENT PRIMARY KEY,
                     pc_name VARCHAR(255) NOT NULL,
                     zone_id INT NOT NULL,
                     status ENUM('AVAILABLE', 'IN_USE', 'MAINTENANCE', 'BOOKED') NOT NULL,
                     configuration TEXT,
                     FOREIGN KEY (zone_id) REFERENCES pc_zones(zone_id)
);

CREATE TABLE products (
                          product_id INT AUTO_INCREMENT PRIMARY KEY,
                          product_name VARCHAR(255) NOT NULL,
                          description TEXT,
                          price DECIMAL(10, 2) NOT NULL,
                          stock_quantity INT DEFAULT 0,
                          category ENUM('FOOD', 'DRINK', 'CARD') NOT NULL
);

CREATE TABLE bookings (
                          customer_id INT NOT NULL,
                          pc_id INT NOT NULL,
                          start_time DATETIME NOT NULL,
                          expected_end_time DATETIME NOT NULL,
                          actual_end_time DATETIME,
                          status ENUM('PENDING', 'ACTIVE', 'COMPLETED', 'CANCELLED') NOT NULL,
                          total_fee DECIMAL(10, 2),
                          FOREIGN KEY (customer_id) REFERENCES users(user_id),
                          FOREIGN KEY (pc_id) REFERENCES pcs(pc_id)
);

CREATE TABLE orders (
                        order_id INT AUTO_INCREMENT PRIMARY KEY,
                        booking_id INT,
                        customer_id INT NOT NULL,
                        order_time DATETIME NOT NULL,
                        status ENUM('PENDING', 'PREPARING', 'SERVED', 'PAID') NOT NULL,
                        total_amount DECIMAL(10, 2) NOT NULL,
                        discount_code VARCHAR(255),
                        FOREIGN KEY (booking_id) REFERENCES bookings(customer_id),
                        FOREIGN KEY (customer_id) REFERENCES users(user_id)
);

CREATE TABLE order_details (
                               detail_id INT AUTO_INCREMENT PRIMARY KEY,
                               order_id INT NOT NULL,
                               product_id INT NOT NULL,
                               quantity INT NOT NULL,
                               unit_price DECIMAL(10, 2) NOT NULL,
                               FOREIGN KEY (order_id) REFERENCES orders(order_id),
                               FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE transactions (
                              transaction_id INT AUTO_INCREMENT PRIMARY KEY,
                              user_id INT NOT NULL,
                              amount DECIMAL(10, 2) NOT NULL,
                              transaction_type ENUM('DEPOSIT', 'PAYMENT', 'REFUND') NOT NULL,
                              description VARCHAR(255),
                              created_at DATETIME NOT NULL,
                              FOREIGN KEY (user_id) REFERENCES users(user_id)
);

INSERT INTO pc_zones
VALUES
    (1, 'Standard', '5.00'),
    (2, 'VIP', '10.00'),
    (3, 'Stream', '15.00');
