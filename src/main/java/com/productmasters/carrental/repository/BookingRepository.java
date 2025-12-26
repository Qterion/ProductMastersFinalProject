package com.productmasters.carrental.repository;

import com.productmasters.carrental.model.Booking;
import com.productmasters.carrental.model.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByClientId(Long clientId);
    List<Booking> findByCarId(Long carId);
    List<Booking> findByCarOwnerId(Long ownerId);
    List<Booking> findByStatus(BookingStatus status);
}

