CREATE DATABASE IF NOT EXISTS webtech_lab;
USE webtech_lab;
CREATE TABLE IF NOT EXISTS books (id INT PRIMARY KEY, title VARCHAR(100) NOT NULL, price DECIMAL(10,2) NOT NULL CHECK (price >= 0));
INSERT INTO books (id,title,price) VALUES (1,'Learning HTML',399.00),(2,'Learning Java',499.00) ON DUPLICATE KEY UPDATE title=VALUES(title),price=VALUES(price);
