-- liquibase formatted sql

-- changeset gabriel:1
CREATE TABLE truck_appointments (
    id BIGSERIAL PRIMARY KEY,
    truck_plate VARCHAR(10) NOT NULL UNIQUE,
    booking_number VARCHAR(50) NOT NULL,
    appointment_time TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL
);

CREATE TABLE container_blocks (
    id BIGSERIAL PRIMARY KEY,
    container_number VARCHAR(11) NOT NULL,
    block_type VARCHAR(50) NOT NULL,
    active BOOLEAN DEFAULT TRUE
);
