package com.seera.lumi.core.booking.controller.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CancelPartnerBookingResponse {

    private String referenceNo;
    private String status;
    private String partnerCode;
    private Double cancellationFee;
    private Double refundAmount;
    private LocalDateTime cancelledAt;
}
