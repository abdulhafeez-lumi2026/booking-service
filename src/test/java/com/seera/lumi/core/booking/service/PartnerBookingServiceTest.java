package com.seera.lumi.core.booking.service;

import com.seera.lumi.core.booking.controller.request.CreatePartnerBookingRequest;
import com.seera.lumi.core.booking.controller.response.CancelPartnerBookingResponse;
import com.seera.lumi.core.booking.controller.response.PartnerBookingResponse;
import com.seera.lumi.core.booking.entity.Booking;
import com.seera.lumi.core.booking.entity.BookingPartner;
import com.seera.lumi.core.booking.entity.BookingPrice;
import com.seera.lumi.core.booking.enums.BookingSource;
import com.seera.lumi.core.booking.enums.BookingStatus;
import com.seera.lumi.core.booking.exception.BookingNotFoundException;
import com.seera.lumi.core.booking.repository.BookingPartnerRepository;
import com.seera.lumi.core.booking.repository.BookingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PartnerBookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private BookingPartnerRepository bookingPartnerRepository;

    @InjectMocks
    private PartnerBookingService partnerBookingService;

    @Captor
    private ArgumentCaptor<Booking> bookingCaptor;

    @Captor
    private ArgumentCaptor<BookingPartner> partnerCaptor;

    private CreatePartnerBookingRequest request;
    private Booking savedBooking;
    private BookingPartner savedPartner;

    @BeforeEach
    void setUp() {
        LocalDateTime pickup = LocalDateTime.of(2026, 4, 1, 10, 0);
        LocalDateTime dropOff = LocalDateTime.of(2026, 4, 5, 10, 0);

        request = CreatePartnerBookingRequest.builder()
                .partnerCode("TRAVELCO")
                .quoteId("Q-12345")
                .packageType("BASIC")
                .pickupBranchId(1L)
                .dropOffBranchId(2L)
                .pickupDateTime(pickup)
                .dropOffDateTime(dropOff)
                .vehicleGroupId(10L)
                .totalPrice(500.0)
                .rentalSum(400.0)
                .vat(60.0)
                .vatPercentage(15.0)
                .discount(20.0)
                .discountPercentage(5.0)
                .insuranceSum(30.0)
                .dropOffSum(10.0)
                .soldDays(4.0)
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .phone("+966500000000")
                .passportNumber("AB1234567")
                .nationality("US")
                .build();

        BookingPrice bookingPrice = BookingPrice.builder()
                .totalPrice(500.0)
                .rentalSum(400.0)
                .vat(60.0)
                .vatPercentage(15.0)
                .discount(20.0)
                .discountPercentage(5.0)
                .insuranceSum(30.0)
                .dropOffSum(10.0)
                .soldDays(4.0)
                .build();

        savedBooking = Booking.builder()
                .id(100L)
                .referenceNo("PB_ABCDEF1234567890")
                .displayId("PB-ABCDEF12")
                .bookingDateTime(LocalDateTime.now())
                .pickupDateTime(pickup)
                .dropOffDateTime(dropOff)
                .pickupBranchId(1L)
                .dropOffBranchId(2L)
                .vehicleGroupId(10L)
                .status(BookingStatus.CONFIRMED_PAY_LATER)
                .bookingSource(BookingSource.PARTNER)
                .bookingPrice(bookingPrice)
                .createdOn(LocalDateTime.now())
                .updatedOn(LocalDateTime.now())
                .createdBy("TRAVELCO")
                .build();

        savedPartner = BookingPartner.builder()
                .id(50L)
                .bookingId(100L)
                .partnerCode("TRAVELCO")
                .bookingMode("PAY_LATER")
                .source("PARTNER")
                .packageType("BASIC")
                .quoteId("Q-12345")
                .driverFirstName("John")
                .driverLastName("Doe")
                .driverEmail("john.doe@example.com")
                .driverPhone("+966500000000")
                .driverPassportNumber("AB1234567")
                .driverNationality("US")
                .build();
    }

    // -------------------------------------------------------------------------
    // createPartnerBooking
    // -------------------------------------------------------------------------

    @Test
    void createPartnerBooking_success() {
        when(bookingRepository.save(any(Booking.class))).thenReturn(savedBooking);
        when(bookingPartnerRepository.save(any(BookingPartner.class))).thenReturn(savedPartner);

        PartnerBookingResponse response = partnerBookingService.createPartnerBooking(request);

        assertNotNull(response);
        assertEquals("PB_ABCDEF1234567890", response.getReferenceNo());
        assertEquals("PB-ABCDEF12", response.getDisplayId());
        assertEquals("TRAVELCO", response.getPartnerCode());
        assertEquals("PAY_LATER", response.getBookingMode());
        assertEquals("John", response.getDriverFirstName());
        assertEquals("Doe", response.getDriverLastName());
        assertEquals("john.doe@example.com", response.getDriverEmail());
        assertEquals("SAR", response.getCurrency());
        assertEquals(500.0, response.getTotalPrice());
        assertEquals(400.0, response.getRentalSum());
        assertEquals(60.0, response.getVat());
        assertEquals(20.0, response.getDiscount());

        verify(bookingRepository).save(any(Booking.class));
        verify(bookingPartnerRepository).save(any(BookingPartner.class));
    }

    @Test
    void createPartnerBooking_setsCorrectStatus() {
        when(bookingRepository.save(bookingCaptor.capture())).thenReturn(savedBooking);
        when(bookingPartnerRepository.save(any(BookingPartner.class))).thenReturn(savedPartner);

        partnerBookingService.createPartnerBooking(request);

        Booking capturedBooking = bookingCaptor.getValue();
        assertEquals(BookingStatus.CONFIRMED_PAY_LATER, capturedBooking.getStatus());
    }

    @Test
    void createPartnerBooking_setsPartnerSource() {
        when(bookingRepository.save(bookingCaptor.capture())).thenReturn(savedBooking);
        when(bookingPartnerRepository.save(any(BookingPartner.class))).thenReturn(savedPartner);

        partnerBookingService.createPartnerBooking(request);

        Booking capturedBooking = bookingCaptor.getValue();
        assertEquals(BookingSource.PARTNER, capturedBooking.getBookingSource());
        assertEquals("TRAVELCO", capturedBooking.getCreatedBy());
    }

    @Test
    void createPartnerBooking_savesBookingPartner() {
        when(bookingRepository.save(any(Booking.class))).thenReturn(savedBooking);
        when(bookingPartnerRepository.save(partnerCaptor.capture())).thenReturn(savedPartner);

        partnerBookingService.createPartnerBooking(request);

        BookingPartner capturedPartner = partnerCaptor.getValue();
        assertEquals(100L, capturedPartner.getBookingId());
        assertEquals("TRAVELCO", capturedPartner.getPartnerCode());
        assertEquals("PAY_LATER", capturedPartner.getBookingMode());
        assertEquals("PARTNER", capturedPartner.getSource());
        assertEquals("BASIC", capturedPartner.getPackageType());
        assertEquals("Q-12345", capturedPartner.getQuoteId());
        assertEquals("John", capturedPartner.getDriverFirstName());
        assertEquals("Doe", capturedPartner.getDriverLastName());
        assertEquals("john.doe@example.com", capturedPartner.getDriverEmail());
        assertEquals("+966500000000", capturedPartner.getDriverPhone());
        assertEquals("AB1234567", capturedPartner.getDriverPassportNumber());
        assertEquals("US", capturedPartner.getDriverNationality());
    }

    // -------------------------------------------------------------------------
    // getPartnerBooking
    // -------------------------------------------------------------------------

    @Test
    void getPartnerBooking_success() {
        when(bookingRepository.findByReferenceNo("PB_ABCDEF1234567890")).thenReturn(Optional.of(savedBooking));
        when(bookingPartnerRepository.findByBookingId(100L)).thenReturn(Optional.of(savedPartner));

        PartnerBookingResponse response = partnerBookingService.getPartnerBooking("PB_ABCDEF1234567890");

        assertNotNull(response);
        assertEquals("PB_ABCDEF1234567890", response.getReferenceNo());
        assertEquals("TRAVELCO", response.getPartnerCode());
        assertEquals(500.0, response.getTotalPrice());
        verify(bookingRepository).findByReferenceNo("PB_ABCDEF1234567890");
        verify(bookingPartnerRepository).findByBookingId(100L);
    }

    @Test
    void getPartnerBooking_bookingNotFound_throwsException() {
        when(bookingRepository.findByReferenceNo("PB_NONEXISTENT")).thenReturn(Optional.empty());

        BookingNotFoundException ex = assertThrows(BookingNotFoundException.class,
                () -> partnerBookingService.getPartnerBooking("PB_NONEXISTENT"));

        assertTrue(ex.getMessage().contains("PB_NONEXISTENT"));
        verify(bookingPartnerRepository, never()).findByBookingId(anyLong());
    }

    @Test
    void getPartnerBooking_partnerNotFound_throwsException() {
        when(bookingRepository.findByReferenceNo("PB_ABCDEF1234567890")).thenReturn(Optional.of(savedBooking));
        when(bookingPartnerRepository.findByBookingId(100L)).thenReturn(Optional.empty());

        BookingNotFoundException ex = assertThrows(BookingNotFoundException.class,
                () -> partnerBookingService.getPartnerBooking("PB_ABCDEF1234567890"));

        assertTrue(ex.getMessage().contains("PB_ABCDEF1234567890"));
    }

    // -------------------------------------------------------------------------
    // cancelPartnerBooking
    // -------------------------------------------------------------------------

    @Test
    void cancelPartnerBooking_success_confirmedPayLater() {
        savedBooking.setStatus(BookingStatus.CONFIRMED_PAY_LATER);
        when(bookingRepository.findByReferenceNo("PB_ABCDEF1234567890")).thenReturn(Optional.of(savedBooking));
        when(bookingPartnerRepository.findByBookingId(100L)).thenReturn(Optional.of(savedPartner));
        when(bookingRepository.save(any(Booking.class))).thenReturn(savedBooking);
        when(bookingPartnerRepository.save(any(BookingPartner.class))).thenReturn(savedPartner);

        CancelPartnerBookingResponse response = partnerBookingService.cancelPartnerBooking("PB_ABCDEF1234567890");

        assertNotNull(response);
        assertEquals("CANCELLED", response.getStatus());
        assertEquals("PB_ABCDEF1234567890", response.getReferenceNo());
        assertEquals("TRAVELCO", response.getPartnerCode());
        assertNotNull(response.getCancelledAt());
        verify(bookingRepository).save(any(Booking.class));
        verify(bookingPartnerRepository).save(any(BookingPartner.class));
    }

    @Test
    void cancelPartnerBooking_success_confirmed() {
        savedBooking.setStatus(BookingStatus.CONFIRMED);
        when(bookingRepository.findByReferenceNo("PB_ABCDEF1234567890")).thenReturn(Optional.of(savedBooking));
        when(bookingPartnerRepository.findByBookingId(100L)).thenReturn(Optional.of(savedPartner));
        when(bookingRepository.save(any(Booking.class))).thenReturn(savedBooking);
        when(bookingPartnerRepository.save(any(BookingPartner.class))).thenReturn(savedPartner);

        CancelPartnerBookingResponse response = partnerBookingService.cancelPartnerBooking("PB_ABCDEF1234567890");

        assertEquals("CANCELLED", response.getStatus());
        verify(bookingRepository).save(bookingCaptor.capture());
        assertEquals(BookingStatus.CANCELLED, bookingCaptor.getValue().getStatus());
    }

    @Test
    void cancelPartnerBooking_notCancellable_throwsIllegalState() {
        savedBooking.setStatus(BookingStatus.COMPLETED);
        when(bookingRepository.findByReferenceNo("PB_ABCDEF1234567890")).thenReturn(Optional.of(savedBooking));
        when(bookingPartnerRepository.findByBookingId(100L)).thenReturn(Optional.of(savedPartner));

        IllegalStateException ex = assertThrows(IllegalStateException.class,
                () -> partnerBookingService.cancelPartnerBooking("PB_ABCDEF1234567890"));

        assertTrue(ex.getMessage().contains("cannot be cancelled"));
        assertTrue(ex.getMessage().contains("COMPLETED"));
        verify(bookingRepository, never()).save(any(Booking.class));
    }

    @Test
    void cancelPartnerBooking_setsZeroCancellationFee() {
        savedBooking.setStatus(BookingStatus.CONFIRMED_PAY_LATER);
        when(bookingRepository.findByReferenceNo("PB_ABCDEF1234567890")).thenReturn(Optional.of(savedBooking));
        when(bookingPartnerRepository.findByBookingId(100L)).thenReturn(Optional.of(savedPartner));
        when(bookingRepository.save(any(Booking.class))).thenReturn(savedBooking);
        when(bookingPartnerRepository.save(partnerCaptor.capture())).thenReturn(savedPartner);

        CancelPartnerBookingResponse response = partnerBookingService.cancelPartnerBooking("PB_ABCDEF1234567890");

        assertEquals(0.0, response.getCancellationFee());
        assertEquals(0.0, response.getRefundAmount());

        BookingPartner capturedPartner = partnerCaptor.getValue();
        assertEquals(BigDecimal.ZERO, capturedPartner.getCancellationFee());
        assertNotNull(capturedPartner.getCancelledAt());
    }

    // -------------------------------------------------------------------------
    // listPartnerBookings
    // -------------------------------------------------------------------------

    @Test
    void listPartnerBookings_success() {
        BookingPartner partner2 = BookingPartner.builder()
                .id(51L)
                .bookingId(101L)
                .partnerCode("TRAVELCO")
                .bookingMode("PAY_LATER")
                .source("PARTNER")
                .driverFirstName("Jane")
                .driverLastName("Smith")
                .driverEmail("jane@example.com")
                .build();

        Booking booking2 = Booking.builder()
                .id(101L)
                .referenceNo("PB_SECOND0000000000")
                .displayId("PB-SECOND00")
                .status(BookingStatus.CONFIRMED)
                .bookingSource(BookingSource.PARTNER)
                .pickupBranchId(3L)
                .dropOffBranchId(4L)
                .vehicleGroupId(20L)
                .bookingPrice(BookingPrice.builder().totalPrice(300.0).build())
                .build();

        when(bookingPartnerRepository.findByPartnerCode("TRAVELCO")).thenReturn(List.of(savedPartner, partner2));
        when(bookingRepository.findById(100L)).thenReturn(Optional.of(savedBooking));
        when(bookingRepository.findById(101L)).thenReturn(Optional.of(booking2));

        List<PartnerBookingResponse> responses = partnerBookingService.listPartnerBookings("TRAVELCO");

        assertEquals(2, responses.size());
        assertEquals("PB_ABCDEF1234567890", responses.get(0).getReferenceNo());
        assertEquals("PB_SECOND0000000000", responses.get(1).getReferenceNo());
    }

    @Test
    void listPartnerBookings_emptyList() {
        when(bookingPartnerRepository.findByPartnerCode("UNKNOWN")).thenReturn(Collections.emptyList());

        List<PartnerBookingResponse> responses = partnerBookingService.listPartnerBookings("UNKNOWN");

        assertNotNull(responses);
        assertTrue(responses.isEmpty());
        verify(bookingRepository, never()).findById(anyLong());
    }

    @Test
    void listPartnerBookings_skipsNullBookings() {
        BookingPartner orphanPartner = BookingPartner.builder()
                .id(52L)
                .bookingId(999L)
                .partnerCode("TRAVELCO")
                .bookingMode("PAY_LATER")
                .source("PARTNER")
                .build();

        when(bookingPartnerRepository.findByPartnerCode("TRAVELCO")).thenReturn(List.of(savedPartner, orphanPartner));
        when(bookingRepository.findById(100L)).thenReturn(Optional.of(savedBooking));
        when(bookingRepository.findById(999L)).thenReturn(Optional.empty());

        List<PartnerBookingResponse> responses = partnerBookingService.listPartnerBookings("TRAVELCO");

        assertEquals(1, responses.size());
        assertEquals("PB_ABCDEF1234567890", responses.get(0).getReferenceNo());
    }
}
