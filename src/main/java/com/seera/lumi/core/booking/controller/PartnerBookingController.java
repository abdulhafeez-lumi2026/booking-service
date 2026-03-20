package com.seera.lumi.core.booking.controller;

import com.seera.lumi.core.booking.controller.request.CreatePartnerBookingRequest;
import com.seera.lumi.core.booking.controller.response.CancelPartnerBookingResponse;
import com.seera.lumi.core.booking.controller.response.PartnerBookingResponse;
import com.seera.lumi.core.booking.service.PartnerBookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/bookings")
@RequiredArgsConstructor
public class PartnerBookingController {

    private final PartnerBookingService partnerBookingService;

    @PostMapping("/partner")
    public ResponseEntity<PartnerBookingResponse> createPartnerBooking(
            @Valid @RequestBody CreatePartnerBookingRequest request) {
        PartnerBookingResponse response = partnerBookingService.createPartnerBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/partner/{referenceNo}")
    public ResponseEntity<PartnerBookingResponse> getPartnerBooking(@PathVariable String referenceNo) {
        PartnerBookingResponse response = partnerBookingService.getPartnerBooking(referenceNo);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/partner/{referenceNo}")
    public ResponseEntity<CancelPartnerBookingResponse> cancelPartnerBooking(@PathVariable String referenceNo) {
        CancelPartnerBookingResponse response = partnerBookingService.cancelPartnerBooking(referenceNo);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/partner")
    public ResponseEntity<List<PartnerBookingResponse>> listPartnerBookings(
            @RequestParam String partnerCode) {
        List<PartnerBookingResponse> response = partnerBookingService.listPartnerBookings(partnerCode);
        return ResponseEntity.ok(response);
    }
}
