package com.seera.lumi.core.booking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "booking_partner")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingPartner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Integer version;

    @Column(name = "booking_id", nullable = false, unique = true)
    private Long bookingId;

    @Column(name = "partner_code", nullable = false)
    private String partnerCode;

    @Column(name = "booking_mode", nullable = false)
    private String bookingMode;

    @Column(name = "source", nullable = false)
    private String source;

    @Column(name = "package_type")
    private String packageType;

    @Column(name = "quote_id")
    private String quoteId;

    // Driver info (passport-only)
    @Column(name = "driver_first_name")
    private String driverFirstName;

    @Column(name = "driver_last_name")
    private String driverLastName;

    @Column(name = "driver_email")
    private String driverEmail;

    @Column(name = "driver_phone")
    private String driverPhone;

    @Column(name = "driver_passport_number")
    private String driverPassportNumber;

    @Column(name = "driver_nationality")
    private String driverNationality;

    // Cancellation
    @Column(name = "cancelled_at")
    private LocalDateTime cancelledAt;

    @Column(name = "cancellation_fee")
    private BigDecimal cancellationFee;

    @Column(name = "created_on")
    private LocalDateTime createdOn;

    @Column(name = "updated_on")
    private LocalDateTime updatedOn;

    @PrePersist
    protected void onCreate() {
        createdOn = LocalDateTime.now();
        updatedOn = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedOn = LocalDateTime.now();
    }
}
