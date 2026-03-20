-- Partner booking metadata in a separate table
-- Does NOT alter the existing booking table
CREATE TABLE IF NOT EXISTS booking_partner (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_id BIGINT NOT NULL,
    partner_code VARCHAR(50) NOT NULL,
    booking_mode VARCHAR(20) NOT NULL DEFAULT 'PAY_LATER',
    source VARCHAR(20) NOT NULL DEFAULT 'PARTNER',
    package_type VARCHAR(10),
    quote_id VARCHAR(255),
    -- Driver info (passport-only, not stored in driver table)
    driver_first_name VARCHAR(255),
    driver_last_name VARCHAR(255),
    driver_email VARCHAR(255),
    driver_phone VARCHAR(50),
    driver_passport_number VARCHAR(100),
    driver_nationality VARCHAR(100),
    -- Cancellation
    cancelled_at DATETIME,
    cancellation_fee DECIMAL(10,2) DEFAULT 0,
    -- Audit
    created_on DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_on DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    version INT NOT NULL DEFAULT 0,
    CONSTRAINT fk_booking_partner_booking FOREIGN KEY (booking_id) REFERENCES booking(id),
    CONSTRAINT uk_booking_partner_booking_id UNIQUE (booking_id)
);

CREATE INDEX idx_booking_partner_code ON booking_partner(partner_code);
CREATE INDEX idx_booking_partner_source ON booking_partner(source);
