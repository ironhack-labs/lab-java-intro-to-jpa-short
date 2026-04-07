-- Normalized Airline Database - Sample Data
-- This data is organized into three normalized tables: customers, flights, and flight_bookings

-- ============================================
-- Customers Table
-- ============================================
INSERT INTO customers (customer_name, customer_status, total_customer_mileage) VALUES
('Agustine Riviera', 'Silver', 115235),
('Alaina Sepulvida', 'None', 6008),
('Tom Jones', 'Gold', 205767),
('Sam Rio', 'None', 2653),
('Jessica James', 'Silver', 127656),
('Ana Janco', 'Silver', 136773),
('Jennifer Cortez', 'Gold', 300582),
('Christian Janco', 'Silver', 14642);

-- ============================================
-- Flights Table
-- ============================================
INSERT INTO flights (flight_number, aircraft, total_aircraft_seats, flight_mileage) VALUES
('DL143', 'Boeing 747', 400, 135),
('DL122', 'Airbus A330', 236, 4370),
('DL53', 'Boeing 777', 264, 2078),
('DL222', 'Boeing 777', 264, 1765),
('DL37', 'Boeing 747', 400, 531);

-- ============================================
-- Flight Bookings Table
-- ============================================
-- Agustine Riviera (customer_id = 1) bookings
INSERT INTO flight_bookings (customer_id, flight_id) VALUES
(1, 1),  -- Agustine Riviera → DL143 (Boeing 747)
(1, 2),  -- Agustine Riviera → DL122 (Airbus A330)

-- Alaina Sepulvida (customer_id = 2) bookings
(2, 2),  -- Alaina Sepulvida → DL122 (Airbus A330)

-- Tom Jones (customer_id = 3) bookings
(3, 2),  -- Tom Jones → DL122 (Airbus A330)
(3, 3),  -- Tom Jones → DL53 (Boeing 777)
(3, 4),  -- Tom Jones → DL222 (Boeing 777)

-- Sam Rio (customer_id = 4) bookings
(4, 1),  -- Sam Rio → DL143 (Boeing 747)
(4, 5),  -- Sam Rio → DL37 (Boeing 747)

-- Jessica James (customer_id = 5) bookings
(5, 1),  -- Jessica James → DL143 (Boeing 747)
(5, 2),  -- Jessica James → DL122 (Airbus A330)

-- Ana Janco (customer_id = 6) bookings
(6, 4),  -- Ana Janco → DL222 (Boeing 777)

-- Jennifer Cortez (customer_id = 7) bookings
(7, 4),  -- Jennifer Cortez → DL222 (Boeing 777)

-- Christian Janco (customer_id = 8) bookings
(8, 4);  -- Christian Janco → DL222 (Boeing 777)
