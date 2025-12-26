package com.productmasters.carrental.repository;

import com.productmasters.carrental.model.Booking;
import com.productmasters.carrental.model.BookingStatus;
import com.productmasters.carrental.model.Car;
import com.productmasters.carrental.model.Role;
import com.productmasters.carrental.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class BookingRepositoryTest {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private UserRepository userRepository;

    private User client;
    private Car car;
    private Booking booking;

    @BeforeEach
    void setUp() {
        User owner = new User();
        owner.setEmail("owner@test.com");
        owner.setPassword("password");
        owner.setFirstName("Owner");
        owner.setLastName("Test");
        owner.setPhoneNumber("+7 (999) 222-22-22");
        owner.setRole(Role.OWNER);
        owner.setCreatedAt(LocalDateTime.now());
        owner.setUpdatedAt(LocalDateTime.now());
        owner = userRepository.save(owner);

        client = new User();
        client.setEmail("client@test.com");
        client.setPassword("password");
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

        booking = new Booking();
        booking.setCar(car);
        booking.setClient(client);
        booking.setStartDate(LocalDate.now().plusDays(1));
        booking.setEndDate(LocalDate.now().plusDays(5));
        booking.setTotalPrice(new BigDecimal("14000.00"));
        booking.setStatus(BookingStatus.PENDING);
        booking.setCreatedAt(LocalDateTime.now());
        booking.setUpdatedAt(LocalDateTime.now());
    }

    @Test
    void shouldSaveBooking() {
        Booking saved = bookingRepository.save(booking);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getStatus()).isEqualTo(BookingStatus.PENDING);
    }

    @Test
    void shouldFindBookingsByClientId() {
        bookingRepository.save(booking);
        List<Booking> bookings = bookingRepository.findByClientId(client.getId());
        assertThat(bookings).hasSize(1);
    }

    @Test
    void shouldFindBookingsByCarId() {
        bookingRepository.save(booking);
        List<Booking> bookings = bookingRepository.findByCarId(car.getId());
        assertThat(bookings).hasSize(1);
    }

    @Test
    void shouldFindBookingsByStatus() {
        bookingRepository.save(booking);
        List<Booking> bookings = bookingRepository.findByStatus(BookingStatus.PENDING);
        assertThat(bookings).hasSize(1);
    }
}

