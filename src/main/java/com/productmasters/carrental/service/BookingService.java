package com.productmasters.carrental.service;

import com.productmasters.carrental.dto.BookingDto;
import com.productmasters.carrental.dto.CreateBookingRequest;
import com.productmasters.carrental.dto.UpdateBookingStatusRequest;
import com.productmasters.carrental.model.Booking;
import com.productmasters.carrental.model.BookingStatus;
import com.productmasters.carrental.model.Car;
import com.productmasters.carrental.model.User;
import com.productmasters.carrental.repository.BookingRepository;
import com.productmasters.carrental.repository.CarRepository;
import com.productmasters.carrental.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public BookingDto createBooking(String clientEmail, CreateBookingRequest request) {
        Car car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (!car.getAvailable()) {
            throw new RuntimeException("Car is not available");
        }

        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new RuntimeException("Start date must be before end date");
        }

        User client = userRepository.findByEmail(clientEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;
        BigDecimal totalPrice = car.getDailyPrice().multiply(BigDecimal.valueOf(days));

        Booking booking = new Booking();
        booking.setCar(car);
        booking.setClient(client);
        booking.setStartDate(request.getStartDate());
        booking.setEndDate(request.getEndDate());
        booking.setTotalPrice(totalPrice);
        booking.setStatus(BookingStatus.PENDING);
        booking.setNotes(request.getNotes());

        booking = bookingRepository.save(booking);
        return convertToDto(booking);
    }

    public BookingDto getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return convertToDto(booking);
    }

    @Transactional
    public BookingDto updateBookingStatus(Long id, String ownerEmail, UpdateBookingStatusRequest request) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getCar().getOwner().getEmail().equals(ownerEmail)) {
            throw new RuntimeException("You don't have permission to update this booking");
        }

        booking.setStatus(request.getStatus());

        if (request.getStatus() == BookingStatus.CONFIRMED || request.getStatus() == BookingStatus.ACTIVE) {
            booking.getCar().setAvailable(false);
        } else if (request.getStatus() == BookingStatus.COMPLETED || request.getStatus() == BookingStatus.CANCELLED) {
            booking.getCar().setAvailable(true);
        }

        booking = bookingRepository.save(booking);
        return convertToDto(booking);
    }

    public List<BookingDto> getUserBookings(String clientEmail) {
        User client = userRepository.findByEmail(clientEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return bookingRepository.findByClientId(client.getId()).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private BookingDto convertToDto(Booking booking) {
        return new BookingDto(
                booking.getId(),
                booking.getCar().getId(),
                booking.getCar().getBrand(),
                booking.getCar().getModel(),
                booking.getClient().getId(),
                booking.getClient().getFirstName() + " " + booking.getClient().getLastName(),
                booking.getStartDate(),
                booking.getEndDate(),
                booking.getTotalPrice(),
                booking.getStatus(),
                booking.getNotes(),
                booking.getCreatedAt()
        );
    }
}

