package com.productmasters.carrental.service;

import com.productmasters.carrental.dto.BookingDto;
import com.productmasters.carrental.dto.CreateBookingRequest;
import com.productmasters.carrental.integration.IntegrationTestBase;
import com.productmasters.carrental.model.BookingStatus;
import com.productmasters.carrental.model.Car;
import com.productmasters.carrental.model.Role;
import com.productmasters.carrental.model.User;
import com.productmasters.carrental.repository.CarRepository;
import com.productmasters.carrental.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@Transactional
class BookingServiceTest extends IntegrationTestBase {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private User client;
    private Car car;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
        carRepository.deleteAll();

        User owner = new User();
        owner.setEmail("owner@test.com");
        owner.setPassword(passwordEncoder.encode("password123"));
        owner.setFirstName("Owner");
        owner.setLastName("Test");
        owner.setPhoneNumber("+7 (999) 222-22-22");
        owner.setRole(Role.OWNER);
        owner.setCreatedAt(LocalDateTime.now());
        owner.setUpdatedAt(LocalDateTime.now());
        owner = userRepository.save(owner);

        client = new User();
        client.setEmail("client@test.com");
        client.setPassword(passwordEncoder.encode("password123"));
        client.setFirstName("Client");
        client.setLastName("Test");
        client.setPhoneNumber("+7 (999) 111-11-11");
        client.setRole(Role.CLIENT);
        client.setCreatedAt(LocalDateTime.now());
        client.setUpdatedAt(LocalDateTime.now());
        client = userRepository.save(client);

        car = new Car();
        car.setBrand("Toyota");
        car.setModel("Camry");
        car.setYear(2022);
        car.setColor("White");
        car.setLicensePlate("TEST001");
        car.setDailyPrice(new BigDecimal("3500.00"));
        car.setAvailable(true);
        car.setOwner(owner);
        car.setCreatedAt(LocalDateTime.now());
        car.setUpdatedAt(LocalDateTime.now());
        car = carRepository.save(car);
    }

    @Test
    void shouldCreateBooking() {
        CreateBookingRequest request = new CreateBookingRequest();
        request.setCarId(car.getId());
        request.setStartDate(LocalDate.now().plusDays(1));
        request.setEndDate(LocalDate.now().plusDays(5));

        BookingDto booking = bookingService.createBooking(client.getEmail(), request);

        assertThat(booking.getId()).isNotNull();
        assertThat(booking.getCarId()).isEqualTo(car.getId());
        assertThat(booking.getClientId()).isEqualTo(client.getId());
        assertThat(booking.getStatus()).isEqualTo(BookingStatus.PENDING);
    }

    @Test
    void shouldGetUserBookings() {
        CreateBookingRequest request = new CreateBookingRequest();
        request.setCarId(car.getId());
        request.setStartDate(LocalDate.now().plusDays(1));
        request.setEndDate(LocalDate.now().plusDays(5));

        bookingService.createBooking(client.getEmail(), request);
        var bookings = bookingService.getUserBookings(client.getEmail());

        assertThat(bookings).hasSize(1);
    }
}

