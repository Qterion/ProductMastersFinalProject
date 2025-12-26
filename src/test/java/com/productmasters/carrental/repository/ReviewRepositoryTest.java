package com.productmasters.carrental.repository;

import com.productmasters.carrental.model.Car;
import com.productmasters.carrental.model.Review;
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
class ReviewRepositoryTest {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private UserRepository userRepository;

    private User user;
    private Car car;
    private Review review;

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

        user = new User();
        user.setEmail("user@test.com");
        user.setPassword("password");
        user.setFirstName("User");
        user.setLastName("Test");
        user.setPhoneNumber("+7 (999) 111-11-11");
        user.setRole(Role.CLIENT);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        user = userRepository.save(user);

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

        review = new Review();
        review.setCar(car);
        review.setUser(user);
        review.setRating(5);
        review.setComment("Отличный автомобиль!");
        review.setCreatedAt(LocalDateTime.now());
        review.setUpdatedAt(LocalDateTime.now());
    }

    @Test
    void shouldSaveReview() {
        Review saved = reviewRepository.save(review);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getRating()).isEqualTo(5);
    }

    @Test
    void shouldFindReviewsByCarId() {
        reviewRepository.save(review);
        List<Review> reviews = reviewRepository.findByCarId(car.getId());
        assertThat(reviews).hasSize(1);
    }

    @Test
    void shouldFindReviewsByUserId() {
        reviewRepository.save(review);
        List<Review> reviews = reviewRepository.findByUserId(user.getId());
        assertThat(reviews).hasSize(1);
    }
}

