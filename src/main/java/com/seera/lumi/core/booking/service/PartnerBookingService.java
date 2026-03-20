package com.seera.lumi.core.booking.service;

import com.seera.lumi.core.booking.controller.request.CreatePartnerBookingRequest;
import com.seera.lumi.core.booking.controller.response.CancelPartnerBookingResponse;
import com.seera.lumi.core.booking.controller.response.PartnerBookingResponse;
import com.seera.lumi.core.booking.entity.Booking;
import com.seera.lumi.core.booking.entity.BookingPrice;
import com.seera.lumi.core.booking.enums.BookingSource;
import com.seera.lumi.core.booking.enums.BookingStatus;
import com.seera.lumi.core.booking.exception.BookingNotFoundException;
import com.seera.lumi.core.booking.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PartnerBookingService {

    private static final String SOURCE_PARTNER = "PARTNER";
    private static final String BOOKING_MODE_PAY_LATER = "PAY_LATER";
    private static final String CURRENCY_SAR = "SAR";
    private static final Set<BookingStatus> CANCELLABLE_STATUSES = Set.of(
            BookingStatus.CONFIRMED_PAY_LATER,
            BookingStatus.CONFIRMED
    );

    private final BookingRepository bookingRepository;

    @Transactional
    public PartnerBookingResponse createPartnerBooking(CreatePartnerBookingRequest request) {
        log.info("Creating partner booking for partner: {}, quoteId: {}", request.getPartnerCode(), request.getQuoteId());

        String referenceNo = "PB_" + UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
        String displayId = "PB-" + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();

        BookingPrice bookingPrice = BookingPrice.builder()
                .totalPrice(request.getTotalPrice())
                .rentalSum(request.getRentalSum())
                .vat(request.getVat())
                .vatPercentage(request.getVatPercentage())
                .discount(request.getDiscount())
                .discountPercentage(request.getDiscountPercentage())
                .insuranceSum(request.getInsuranceSum())
                .dropOffSum(request.getDropOffSum())
                .soldDays(request.getSoldDays())
                .build();

        LocalDateTime now = LocalDateTime.now();

        Booking booking = Booking.builder()
                .referenceNo(referenceNo)
                .displayId(displayId)
                .bookingDateTime(now)
                .pickupDateTime(request.getPickupDateTime())
                .dropOffDateTime(request.getDropOffDateTime())
                .pickupBranchId(request.getPickupBranchId())
                .dropOffBranchId(request.getDropOffBranchId())
                .vehicleGroupId(request.getVehicleGroupId())
                .status(BookingStatus.CONFIRMED_PAY_LATER)
                .bookingSource(BookingSource.PARTNER)
                .bookingPrice(bookingPrice)
                .source(SOURCE_PARTNER)
                .partnerCode(request.getPartnerCode())
                .bookingMode(BOOKING_MODE_PAY_LATER)
                .createdOn(now)
                .updatedOn(now)
                .createdBy(request.getPartnerCode())
                .build();

        booking = bookingRepository.save(booking);

        log.info("Partner booking created: referenceNo={}, displayId={}", referenceNo, displayId);

        return toResponse(booking, request.getFirstName(), request.getLastName(), request.getEmail());
    }

    @Transactional(readOnly = true)
    public PartnerBookingResponse getPartnerBooking(String referenceNo) {
        Booking booking = bookingRepository.findByReferenceNo(referenceNo)
                .orElseThrow(() -> new BookingNotFoundException("referenceNo", referenceNo));

        return toResponse(booking, null, null, null);
    }

    @Transactional
    public CancelPartnerBookingResponse cancelPartnerBooking(String referenceNo) {
        Booking booking = bookingRepository.findByReferenceNo(referenceNo)
                .orElseThrow(() -> new BookingNotFoundException("referenceNo", referenceNo));

        if (!SOURCE_PARTNER.equals(booking.getSource())) {
            throw new IllegalArgumentException("Booking " + referenceNo + " is not a partner booking");
        }

        if (!CANCELLABLE_STATUSES.contains(booking.getStatus())) {
            throw new IllegalStateException(
                    "Booking " + referenceNo + " cannot be cancelled. Current status: " + booking.getStatus());
        }

        booking.setStatus(BookingStatus.CANCELLED);
        booking.setUpdatedOn(LocalDateTime.now());
        bookingRepository.save(booking);

        log.info("Partner booking cancelled: referenceNo={}", referenceNo);

        return CancelPartnerBookingResponse.builder()
                .referenceNo(booking.getReferenceNo())
                .status(BookingStatus.CANCELLED.name())
                .partnerCode(booking.getPartnerCode())
                .cancellationFee(0.0)
                .refundAmount(0.0)
                .cancelledAt(LocalDateTime.now())
                .build();
    }

    @Transactional(readOnly = true)
    public List<PartnerBookingResponse> listPartnerBookings(String partnerCode) {
        List<Booking> bookings = bookingRepository.findByPartnerCode(partnerCode);
        return bookings.stream()
                .map(b -> toResponse(b, null, null, null))
                .collect(Collectors.toList());
    }

    private PartnerBookingResponse toResponse(Booking booking, String firstName, String lastName, String email) {
        PartnerBookingResponse.PartnerBookingResponseBuilder builder = PartnerBookingResponse.builder()
                .referenceNo(booking.getReferenceNo())
                .displayId(booking.getDisplayId())
                .status(booking.getStatus() != null ? booking.getStatus().name() : null)
                .partnerCode(booking.getPartnerCode())
                .bookingMode(booking.getBookingMode())
                .pickupDateTime(booking.getPickupDateTime())
                .dropOffDateTime(booking.getDropOffDateTime())
                .pickupBranchId(booking.getPickupBranchId())
                .dropOffBranchId(booking.getDropOffBranchId())
                .vehicleGroupId(booking.getVehicleGroupId())
                .driverFirstName(firstName)
                .driverLastName(lastName)
                .driverEmail(email)
                .currency(CURRENCY_SAR)
                .createdOn(booking.getCreatedOn());

        if (booking.getBookingPrice() != null) {
            builder.totalPrice(booking.getBookingPrice().getTotalPrice())
                    .rentalSum(booking.getBookingPrice().getRentalSum())
                    .vat(booking.getBookingPrice().getVat())
                    .discount(booking.getBookingPrice().getDiscount());
        }

        return builder.build();
    }
}
