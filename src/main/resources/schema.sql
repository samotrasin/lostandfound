-- Create database
CREATE DATABASE IF NOT EXISTS lostandfound_db;
USE lostandfound_db;

-- Drop existing tables if they exist (be careful in production!)
DROP TABLE IF EXISTS returned_items;
DROP TABLE IF EXISTS found_items;
DROP TABLE IF EXISTS lost_items;

-- users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone_number VARCHAR(20),
    password VARCHAR(255) NOT NULL,
    joined_date DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- lost_items table
CREATE TABLE IF NOT EXISTS lost_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    image_url VARCHAR(500),
    lost_date VARCHAR(50),
    created_date VARCHAR(50),
    updated_date VARCHAR(50),
    location VARCHAR(255),
    category VARCHAR(100),
    user_id BIGINT,
    FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- found_items table  
CREATE TABLE IF NOT EXISTS found_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    image_url VARCHAR(500),
    found_date VARCHAR(50),
    created_date VARCHAR(50),
    updated_date VARCHAR(50),
    location VARCHAR(255),
    category VARCHAR(100),
    user_id BIGINT,
    FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- returned_items table
CREATE TABLE IF NOT EXISTS returned_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    image_url VARCHAR(500),
    returned_date VARCHAR(50),
    created_date VARCHAR(50),
    updated_date VARCHAR(50),
    location VARCHAR(255),
    category VARCHAR(100),
    owner_id BIGINT,
    finder_id BIGINT,
    original_lost_item_id BIGINT,
    original_found_item_id BIGINT,
    FOREIGN KEY(owner_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY(finder_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY(original_lost_item_id) REFERENCES lost_items(id) ON DELETE SET NULL,
    FOREIGN KEY(original_found_item_id) REFERENCES found_items(id) ON DELETE SET NULL
);

-- Insert sample users
INSERT IGNORE INTO users (name, email, phone_number, password, joined_date) VALUES 
('John Smith', 'john.smith@email.com', '+1234567890', 'password123', '2025-08-01 10:00:00'),
('Sarah Johnson', 'sarah.johnson@email.com', '+1987654321', 'password456', '2025-08-05 14:30:00'),
('Mike Davis', 'mike.davis@email.com', '+1555123456', 'password789', '2025-08-10 09:15:00');

-- Insert sample lost items
INSERT IGNORE INTO lost_items (title, description, image_url, lost_date, created_date, updated_date, location, category, user_id) VALUES 
('Blue Wallet', 'Lost my blue leather wallet with ID cards and credit cards', 'https://example.com/blue_wallet.jpg', '2025-08-11', '2025-08-11T10:00:00', '2025-08-11T10:00:00', 'Main Parking Lot', 'Personal Items', 1),
('Car Keys with Teddy Bear', 'Lost Toyota car keys with small brown teddy bear keychain', 'https://example.com/car_keys.jpg', '2025-08-13', '2025-08-13T15:30:00', '2025-08-13T15:30:00', 'Building A, 3rd Floor', 'Keys', 2);

-- Insert sample found items  
INSERT IGNORE INTO found_items (title, description, image_url, found_date, created_date, updated_date, location, category, user_id) VALUES 
('Black iPhone 14', 'Found black iPhone 14 with blue case near main library', 'https://example.com/iphone14.jpg', '2025-08-10', '2025-08-10T12:00:00', '2025-08-10T12:00:00', 'Main Library, 2nd Floor', 'Electronics', 2),
('Red Backpack', 'Red Adidas backpack found in cafeteria with textbooks', 'https://example.com/red_backpack.jpg', '2025-08-12', '2025-08-12T11:00:00', '2025-08-12T11:00:00', 'Student Cafeteria', 'Bags', 3);

-- Insert sample returned items
INSERT IGNORE INTO returned_items (title, description, image_url, returned_date, created_date, updated_date, location, category, owner_id, finder_id, original_lost_item_id, original_found_item_id) VALUES 
('Silver Wedding Ring', 'Wedding ring successfully returned to owner', 'https://example.com/wedding_ring.jpg', '2025-08-14T16:00:00', '2025-08-14T16:00:00', '2025-08-14T16:00:00', 'Campus Security Office', 'Jewelry', 1, 3, NULL, NULL);
