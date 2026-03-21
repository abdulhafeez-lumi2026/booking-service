package com.seera.lumi.core.booking.controller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreatePartnerBookingRequest {

    @NotBlank
    private String partnerCode;

    @NotBlank
    private String quoteId;

    private String packageType; // "BASIC" or "FULL"

    private String bookingMode; // "PAY_LATER" or "PAY_NOW" — from partner config

    @NotNull
    private Long pickupBranchId;

    @NotNull
    private Long dropOffBranchId;

    @NotNull
    private LocalDateTime pickupDateTime;

    @NotNull
    private LocalDateTime dropOffDateTime;

    @NotNull
    private Long vehicleGroupId;

    // Pricing snapshot
    private Double totalPrice;
    private Double rentalSum;
    private Double vat;
    private Double vatPercentage;
    private Double discount;
    private Double discountPercentage;
    private Double insuranceSum;
    private Double dropOffSum;
    private Double soldDays;

    // Driver info (passport-only)
    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String email;

    private String phone;

    @NotBlank
    private String passportNumber;

    @NotBlank
    private String nationality;
}
