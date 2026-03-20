package com.seera.lumi.core.booking.repository;

import com.seera.lumi.core.booking.entity.BookingPartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingPartnerRepository extends JpaRepository<BookingPartner, Long> {

    Optional<BookingPartner> findByBookingId(Long bookingId);

    List<BookingPartner> findByPartnerCode(String partnerCode);

    List<BookingPartner> findByPartnerCodeAndSource(String partnerCode, String source);
}
