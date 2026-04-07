# Database Normalization - Airline System

## Exercise 2: Normalize the Airline Database

### Original Unnormalized Data
The original data contained redundant information mixing customer details, flight information, and booking records in a single table.

**Issues in the Original Data:**
- **Repetition**: Customer information (name, status, mileage) repeated for each booking
- **Redundancy**: Flight information (aircraft, seats, mileage) repeated for each booking
- **Anomalies**: Update anomalies if customer changes status; deletion anomalies if a customer has only one booking

---

## Normalized Schema (3NF)

The data has been normalized into **three separate tables**, eliminating data redundancy while preserving relationships:

### Table 1: `CUSTOMERS`
Stores unique customer information.

| Field | Type | Constraints |
|-------|------|-------------|
| customerId | Integer | PRIMARY KEY, AUTO INCREMENT |
| customerName | String | NOT NULL |
| customerStatus | Enum | (Gold, Silver, None) |
| totalCustomerMileage | Integer | |

**Purpose**: Eliminates redundancy of customer data across multiple bookings.

---

### Table 2: `FLIGHTS`
Stores unique flight information.

| Field | Type | Constraints |
|-------|------|-------------|
| flightId | Integer | PRIMARY KEY, AUTO INCREMENT |
| flightNumber | String | NOT NULL, UNIQUE |
| aircraft | String | NOT NULL |
| totalAircraftSeats | Integer | NOT NULL |
| flightMileage | Integer | NOT NULL |

**Purpose**: Eliminates redundancy of flight data across multiple bookings.

---

### Table 3: `FLIGHT_BOOKINGS`
Represents the many-to-many relationship between customers and flights.

| Field | Type | Constraints |
|-------|------|-------------|
| bookingId | Integer | PRIMARY KEY, AUTO INCREMENT |
| customerId | Integer | FOREIGN KEY → CUSTOMERS.customerId |
| flightId | Integer | FOREIGN KEY → FLIGHTS.flightId |

**Purpose**: Tracks which customers have booked which flights without redundancy.

---

## Normalization Steps

### 1NF (First Normal Form)
- ✅ All attributes contain atomic (indivisible) values
- ✅ No repeating groups

### 2NF (Second Normal Form)
- ✅ In 1NF
- ✅ No partial dependencies (all non-key attributes depend on the entire primary key)
- ✅ Separated flight attributes into FLIGHTS table
- ✅ Separated customer attributes into CUSTOMERS table

### 3NF (Third Normal Form)
- ✅ In 2NF
- ✅ No transitive dependencies (non-key attributes depend only on the primary key)
- ✅ All attributes directly describe the entity, not other attributes

---

## Benefits of Normalization

1. **Eliminates Redundancy**: Customer and flight data stored once
2. **Prevents Update Anomalies**: Changing customer status updates only one record
3. **Prevents Insertion Anomalies**: Can insert flights even if no bookings exist
4. **Prevents Deletion Anomalies**: Deleting a booking doesn't lose flight or customer information
5. **Improves Data Integrity**: Foreign keys maintain referential integrity

---

## Sample Data Mapping

### Example: Agustine Riviera's bookings

**Original Unnormalized Data (Redundant):**
```
Agustine Riviera | Silver | DL143 | Boeing 747 | 400 | 135 | 115235
Agustine Riviera | Silver | DL122 | Airbus A330 | 236 | 4370 | 115235
Agustine Riviera | Silver | DL143 | Boeing 747 | 400 | 135 | 115235
```

**Normalized Data:**

**CUSTOMERS table:**
```
customerId=1, customerName='Agustine Riviera', customerStatus='Silver', totalCustomerMileage=115235
```

**FLIGHTS table:**
```
flightId=1, flightNumber='DL143', aircraft='Boeing 747', totalAircraftSeats=400, flightMileage=135
flightId=2, flightNumber='DL122', aircraft='Airbus A330', totalAircraftSeats=236, flightMileage=4370
```

**FLIGHT_BOOKINGS table:**
```
bookingId=1, customerId=1, flightId=1
bookingId=2, customerId=1, flightId=2
```

Customer information appears once, flight information appears once, and bookings reference them via foreign keys.

---

## JPA Implementation

The Java classes implement this normalized schema:

- **`Customer.java`**: Represents CUSTOMERS table
- **`Flight.java`**: Represents FLIGHTS table
- **`FlightBooking.java`**: Represents FLIGHT_BOOKINGS table with foreign key constraints

Repositories provide data access:
- **`CustomerRepository`**: CRUD operations for customers
- **`FlightRepository`**: CRUD operations for flights
- **`FlightBookingRepository`**: CRUD operations for bookings

Sample data is automatically loaded from `data.sql` on application startup.
