package com.seera.lumi.core.booking.repository;

import com.seera.lumi.core.booking.entity.Booking;
import com.seera.lumi.core.booking.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByReferenceNo(String referenceNo);

    Optional<Booking> findByDisplayId(String displayId);

    List<Booking> findByPartnerCodeAndStatus(String partnerCode, BookingStatus status);

    List<Booking> findByPartnerCode(String partnerCode);
}
