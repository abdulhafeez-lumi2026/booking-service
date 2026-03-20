package com.seera.lumi.core.booking.exception;

public class BookingNotFoundException extends RuntimeException {

    public BookingNotFoundException(String message) {
        super(message);
    }

    public BookingNotFoundException(String field, String value) {
        super("Booking not found with " + field + ": " + value);
    }
}
