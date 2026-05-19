-- liquibase formatted sql

-- changeset gabriel:2
INSERT INTO truck_appointments (truck_plate, booking_number, appointment_time, status)
VALUES ('ABC1D23', 'BOOK-12345', NOW(), 'SCHEDULED');

INSERT INTO container_blocks (container_number, block_type, active)
VALUES ('CONT67890', 'FISCAL_HOLD', TRUE);
