-- Car Rental Platform - Database Setup

-- CREATE DATABASE IF NOT EXISTS car_rental_db;
-- USE car_rental_db;

-- Disable FK checks (needed for safe reset)
SET FOREIGN_KEY_CHECKS = 0;

-- Drop old tables (THIS FIXES YOUR ERROR)
DROP TABLE IF EXISTS bookings;
DROP TABLE IF EXISTS cars;
DROP TABLE IF EXISTS users;

SET FOREIGN_KEY_CHECKS = 1;


CREATE TABLE IF NOT EXISTS users (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(100)  NOT NULL,
    email        VARCHAR(150)  NOT NULL UNIQUE,
    password     VARCHAR(255)  NOT NULL,           -- bcrypt hashed, never plain text
    role         ENUM('CUSTOMER', 'AGENCY') NOT NULL,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS cars (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    agency_id        BIGINT       NOT NULL,
    vehicle_model    VARCHAR(100) NOT NULL,
    vehicle_number   VARCHAR(50)  NOT NULL UNIQUE, 
    seating_capacity INT          NOT NULL CHECK (seating_capacity > 0),
    rent_per_day     DECIMAL(10,2) NOT NULL CHECK (rent_per_day > 0),
    CONSTRAINT fk_cars_agency FOREIGN KEY (agency_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS bookings (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    car_id          BIGINT       NOT NULL,
    customer_id     BIGINT       NOT NULL,
    start_date      DATE         NOT NULL,
    number_of_days  INT          NOT NULL CHECK (number_of_days > 0),
    total_cost      DECIMAL(10,2) NOT NULL,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_bookings_car      FOREIGN KEY (car_id)      REFERENCES cars(id)  ON DELETE CASCADE,
    CONSTRAINT fk_bookings_customer FOREIGN KEY (customer_id) REFERENCES users(id) ON DELETE CASCADE
);


-- Insert users (IGNORE prevents duplicate error)
INSERT IGNORE INTO users (name, email, password, role) VALUES
('SpeedWheels Car Agency', 'agency@speedwheels.com',
 '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', 'AGENCY'),
('Rahul Sharma', 'rahul@example.com',
 '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', 'CUSTOMER');

-- Insert cars
INSERT INTO cars (agency_id, vehicle_model, vehicle_number, seating_capacity, rent_per_day) VALUES
(1, 'Maruti Swift', 'MP-09-AB-1234', 5, 800.00),
(1, 'Honda City', 'MP-09-CD-5678', 5, 1200.00),
(1, 'Toyota Innova', 'MP-09-EF-9012', 7, 1800.00);