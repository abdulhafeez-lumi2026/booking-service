package com.seera.lumi.core.booking.entity;

import com.seera.lumi.core.booking.enums.BookingSource;
import com.seera.lumi.core.booking.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "booking")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    private LocalDateTime createdOn;

    private LocalDateTime updatedOn;

    @Column(name = "reference_no", unique = true)
    private String referenceNo;

    @Column(name = "display_id", unique = true)
    private String displayId;

    @Column(name = "booking_date_time")
    private LocalDateTime bookingDateTime;

    @Column(name = "pickup_date_time")
    private LocalDateTime pickupDateTime;

    @Column(name = "drop_off_date_time")
    private LocalDateTime dropOffDateTime;

    @Column(name = "pickup_branch_id")
    private Long pickupBranchId;

    @Column(name = "drop_off_branch_id")
    private Long dropOffBranchId;

    @Column(name = "vehicle_group_id")
    private Long vehicleGroupId;

    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    @Column(name = "flight_no")
    private String flightNo;

    @Column(name = "driver_uid")
    private String driverUId;

    @Column(name = "user_platform")
    private String userPlatform;

    @Column(name = "booking_source")
    @Enumerated(EnumType.STRING)
    private BookingSource bookingSource;

    @Column(name = "created_by")
    private String createdBy;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "booking_price_id")
    private BookingPrice bookingPrice;

    // NEW partner columns (nullable, won't break ultra)
    @Column(name = "source")
    private String source;

    @Column(name = "partner_code")
    private String partnerCode;

    @Column(name = "booking_mode")
    private String bookingMode;
}
