package com.productmasters.carrental.service;

import com.productmasters.carrental.dto.CarDto;
import com.productmasters.carrental.dto.CreateCarRequest;
import com.productmasters.carrental.integration.IntegrationTestBase;
import com.productmasters.carrental.model.Role;
import com.productmasters.carrental.model.User;
import com.productmasters.carrental.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@Transactional
class CarServiceTest extends IntegrationTestBase {

    @Autowired
    private CarService carService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private User owner;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
        owner = new User();
        owner.setEmail("owner@test.com");
        owner.setPassword(passwordEncoder.encode("password123"));
        owner.setFirstName("Owner");
        owner.setLastName("Test");
        owner.setPhoneNumber("+7 (999) 222-22-22");
        owner.setRole(Role.OWNER);
        owner.setCreatedAt(java.time.LocalDateTime.now());
        owner.setUpdatedAt(java.time.LocalDateTime.now());
        owner = userRepository.save(owner);
    }

    @Test
    void shouldCreateCar() {
        CreateCarRequest request = new CreateCarRequest();
        request.setBrand("Tesla");
        request.setModel("Model 3");
        request.setYear(2023);
        request.setColor("White");
        request.setLicensePlate("TEST001");
        request.setDailyPrice(new BigDecimal("7000.00"));

        CarDto created = carService.createCar(owner.getEmail(), request);

        assertThat(created.getId()).isNotNull();
        assertThat(created.getBrand()).isEqualTo("Tesla");
        assertThat(created.getModel()).isEqualTo("Model 3");
        assertThat(created.getAvailable()).isTrue();
    }

    @Test
    void shouldGetAllCars() {
        CreateCarRequest request = new CreateCarRequest();
        request.setBrand("Tesla");
        request.setModel("Model 3");
        request.setYear(2023);
        request.setColor("White");
        request.setLicensePlate("TEST001");
        request.setDailyPrice(new BigDecimal("7000.00"));

        carService.createCar(owner.getEmail(), request);
        var cars = carService.getAllCars();

        assertThat(cars).isNotEmpty();
    }

    @Test
    void shouldGetCarById() {
        CreateCarRequest request = new CreateCarRequest();
        request.setBrand("Tesla");
        request.setModel("Model 3");
        request.setYear(2023);
        request.setColor("White");
        request.setLicensePlate("TEST001");
        request.setDailyPrice(new BigDecimal("7000.00"));

        CarDto created = carService.createCar(owner.getEmail(), request);
        CarDto found = carService.getCarById(created.getId());

        assertThat(found).isNotNull();
        assertThat(found.getId()).isEqualTo(created.getId());
    }
}

