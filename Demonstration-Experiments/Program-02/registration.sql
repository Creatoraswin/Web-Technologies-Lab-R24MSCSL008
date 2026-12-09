CREATE DATABASE IF NOT EXISTS webtech_lab;
USE webtech_lab;
CREATE TABLE IF NOT EXISTS registration (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL COMMENT 'Encoded salted password hash, never plaintext',
    email_id VARCHAR(254) NOT NULL UNIQUE,
    phone_number CHAR(10) NOT NULL,
    CHECK (phone_number REGEXP '^[0-9]{10}$')
);
DESCRIBE registration;
SELECT id,name,email_id,phone_number FROM registration;
