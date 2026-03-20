-- Add partner-specific columns to existing booking table
-- ALL columns are NULLABLE to avoid breaking ultra-booking-service
ALTER TABLE booking ADD COLUMN source VARCHAR(20) DEFAULT NULL;
ALTER TABLE booking ADD COLUMN partner_code VARCHAR(50) DEFAULT NULL;
ALTER TABLE booking ADD COLUMN booking_mode VARCHAR(20) DEFAULT NULL;

CREATE INDEX idx_booking_source ON booking(source);
CREATE INDEX idx_booking_partner_code ON booking(partner_code);
