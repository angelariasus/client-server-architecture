CREATE TABLE Customer (
    customer_id NUMBER PRIMARY KEY,
    first_name VARCHAR2(50),
    last_name VARCHAR2(50),
    email VARCHAR2(100)
);

CREATE TABLE Room (
    room_id NUMBER PRIMARY KEY,
    room_number VARCHAR2(10),
    type VARCHAR2(20),
    capacity NUMBER
);

CREATE TABLE Reservation (
    reservation_id NUMBER PRIMARY KEY,
    customer_id NUMBER REFERENCES Customer(customer_id),
    room_id NUMBER REFERENCES Room(room_id),
    start_date TIMESTAMP,
    end_date TIMESTAMP,
    status VARCHAR2(20)
);
