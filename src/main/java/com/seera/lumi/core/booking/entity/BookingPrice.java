package com.seera.lumi.core.booking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "booking_price")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingPrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    private String tariff;

    private String rateCode;

    private String rateName;

    private Double totalPrice;

    private Double rentalSum;

    private Double vat;

    private Double vatPercentage;

    private String promoCode;

    private Double discount;

    private Double discountPercentage;

    private Double insuranceSum;

    private Double extrasSum;

    private Double dropOffSum;

    private Double soldDays;

    private Integer dailyKmsAllowance;

    private Double extraKmsCharge;

    private Double payByDriver;

    private Double payByCompany;
}
