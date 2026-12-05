-- OPTIONAL reference script. The app creates these tables automatically
-- (spring.jpa.hibernate.ddl-auto=update), so you do NOT need to run this.

CREATE DATABASE IF NOT EXISTS vehicle_rental;
USE vehicle_rental;

-- One table for Car, Jeep and Bike (JPA SINGLE_TABLE inheritance)
CREATE TABLE IF NOT EXISTS vehicles (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    vehicle_type        VARCHAR(31)  NOT NULL,      -- CAR / JEEP / BIKE
    brand               VARCHAR(255),
    model               VARCHAR(255),
    registration_number VARCHAR(255),
    base_rate_per_day   DOUBLE       NOT NULL,
    available           BIT          NOT NULL DEFAULT 1,
    seats               INT,                         -- Car only
    four_wheel_drive    BIT,                         -- Jeep only
    engine_cc           INT                          -- Bike only
);

CREATE TABLE IF NOT EXISTS rentals (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name  VARCHAR(255),
    customer_phone VARCHAR(255),
    vehicle_id     BIGINT,
    days           INT    NOT NULL,
    total_amount   DOUBLE NOT NULL,
    rented_on      DATE,
    returned       BIT    NOT NULL DEFAULT 0,
    FOREIGN KEY (vehicle_id) REFERENCES vehicles(id)
);
