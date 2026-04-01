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
    (1, 'Standard', '5000.00'),
    (2, 'VIP', '10000.00'),
    (3, 'Stream', '15000.00');

-- Stored procedure để xử lý đặt máy
DELIMITER //

CREATE PROCEDURE sp_create_booking(
    IN p_user_id INT,
    IN p_pc_id INT,
    IN p_hours INT,
    IN p_total_fee DECIMAL(10, 2),
    OUT p_status_code INT -- 0: Thành công, 1: Máy không trống, 2: Không đủ tiền, 3: Lỗi khác
)
BEGIN
    -- Khai báo biến kiểm tra
    DECLARE v_current_balance DECIMAL(10, 2);
    DECLARE v_pc_status VARCHAR(20);

    -- Khai báo trình xử lý lỗi: Nếu có lỗi SQL, thực hiện Rollback
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
        BEGIN
            ROLLBACK;
            SET p_status_code = 3;
        END;

    START TRANSACTION;

    -- 1. Kiểm tra trạng thái máy (Dùng FOR UPDATE để lock dòng này, tránh tranh chấp)
    SELECT status INTO v_pc_status FROM pcs WHERE pc_id = p_pc_id FOR UPDATE;

    IF v_pc_status != 'AVAILABLE' THEN
        SET p_status_code = 1;
        ROLLBACK;
    ELSE
        -- 2. Kiểm tra số dư tài khoản
        SELECT balance INTO v_current_balance FROM users WHERE user_id = p_user_id FOR UPDATE;

        IF v_current_balance < p_total_fee THEN
            SET p_status_code = 2;
            ROLLBACK;
        ELSE
            -- 3. Cập nhật trạng thái máy
            UPDATE pcs SET status = 'BOOKED' WHERE pc_id = p_pc_id;

            -- 4. Trừ tiền người dùng
            UPDATE users SET balance = balance - p_total_fee WHERE user_id = p_user_id;

            -- 5. Thêm bản ghi vào bảng bookings
            INSERT INTO bookings (customer_id, pc_id, start_time, expected_end_time, status, total_fee)
            VALUES (p_user_id, p_pc_id, NOW(), DATE_ADD(NOW(), INTERVAL p_hours HOUR), 'PENDING', p_total_fee);

            -- 6. Ghi log giao dịch
            INSERT INTO transactions (user_id, amount, transaction_type, description, created_at)
            VALUES (p_user_id, p_total_fee, 'PAYMENT', CONCAT('Đặt máy PC ID: ', p_pc_id), NOW());

            -- Hoàn tất thành công
            COMMIT;
            SET p_status_code = 0;
        END IF;
    END IF;
END //

DELIMITER ;

-- Tạo stored procedure để xử lý đặt đồ ăn/uống
DELIMITER //

CREATE PROCEDURE sp_create_order(
    IN p_customer_id INT,
    IN p_product_id INT,
    IN p_quantity INT,
    IN p_total_price DECIMAL(10, 2),
    OUT p_status_code INT -- 0: Thành công, 1: Không đủ số lượng tồn kho, 2: Không đủ tiền, 3: Lỗi khác
)
BEGIN
    DECLARE v_current_balance DECIMAL(10, 2);
    DECLARE v_current_stock INT;
    DECLARE v_order_id INT;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
        BEGIN
            ROLLBACK;
            SET p_status_code = 3;
        END;

    START TRANSACTION;

    -- 1. Kiểm tra số lượng tồn kho
    SELECT stock_quantity INTO v_current_stock FROM products WHERE product_id = p_product_id FOR UPDATE;

    IF v_current_stock < p_quantity THEN
        SET p_status_code = 1;
        ROLLBACK;
    ELSE
        -- 2. Kiểm tra số dư tài khoản
        SELECT balance INTO v_current_balance FROM users WHERE user_id = p_customer_id FOR UPDATE;

        IF v_current_balance < p_total_price THEN
            SET p_status_code = 2;
            ROLLBACK;
        ELSE
            -- 3. Trừ số lượng kho
            UPDATE products SET stock_quantity = stock_quantity - p_quantity WHERE product_id = p_product_id;

            -- 4. Trừ tiền người dùng
            UPDATE users SET balance = balance - p_total_price WHERE user_id = p_customer_id;

            -- 5. Thêm bản ghi vào bảng orders
            INSERT INTO orders (customer_id, order_time, status, total_amount)
            VALUES (p_customer_id, NOW(), 'PENDING', p_total_price);

            -- Lấy ID của order vừa tạo
            SET v_order_id = LAST_INSERT_ID();

            -- 6. Thêm bản ghi vào order_details
            INSERT INTO order_details (order_id, product_id, quantity, unit_price)
            VALUES (v_order_id, p_product_id, p_quantity, p_total_price / p_quantity);

            -- 7. Ghi log giao dịch
            INSERT INTO transactions (user_id, amount, transaction_type, description, created_at)
            VALUES (p_customer_id, p_total_price, 'PAYMENT', CONCAT('Đặt đồ ăn/uống ID: ', p_product_id), NOW());

            COMMIT;
            SET p_status_code = 0;
        END IF;
    END IF;
END //

DELIMITER ;
