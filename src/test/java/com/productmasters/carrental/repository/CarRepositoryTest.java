package com.productmasters.carrental.repository;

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
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class CarRepositoryTest {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private UserRepository userRepository;

    private User owner;
    private Car car;

    @BeforeEach
    void setUp() {
        owner = new User();
        owner.setEmail("owner@test.com");
        owner.setPassword("password");
        owner.setFirstName("Owner");
        owner.setLastName("Test");
        owner.setPhoneNumber("+7 (999) 222-22-22");
        owner.setRole(Role.OWNER);
        owner.setCreatedAt(LocalDateTime.now());
        owner.setUpdatedAt(LocalDateTime.now());
        owner = userRepository.save(owner);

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
    }

    @Test
    void shouldSaveCar() {
        Car saved = carRepository.save(car);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getBrand()).isEqualTo("Toyota");
    }

    @Test
    void shouldFindAvailableCars() {
        carRepository.save(car);
        List<Car> available = carRepository.findByAvailableTrue();
        assertThat(available).hasSize(1);
        assertThat(available.get(0).getAvailable()).isTrue();
    }

    @Test
    void shouldFindCarsByOwner() {
        carRepository.save(car);
        List<Car> ownerCars = carRepository.findByOwnerId(owner.getId());
        assertThat(ownerCars).hasSize(1);
        assertThat(ownerCars.get(0).getOwner().getId()).isEqualTo(owner.getId());
    }
}

