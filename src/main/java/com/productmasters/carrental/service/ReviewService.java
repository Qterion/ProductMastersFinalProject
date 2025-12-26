package com.productmasters.carrental.service;

import com.productmasters.carrental.dto.CreateReviewRequest;
import com.productmasters.carrental.dto.ReviewDto;
import com.productmasters.carrental.model.Car;
import com.productmasters.carrental.model.Review;
import com.productmasters.carrental.model.User;
import com.productmasters.carrental.repository.CarRepository;
import com.productmasters.carrental.repository.ReviewRepository;
import com.productmasters.carrental.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public ReviewDto createReview(Long carId, String userEmail, CreateReviewRequest request) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Review review = new Review();
        review.setCar(car);
        review.setUser(user);
        review.setRating(request.getRating());
        review.setComment(request.getComment());

        review = reviewRepository.save(review);
        return convertToDto(review);
    }

    public List<ReviewDto> getCarReviews(Long carId) {
        return reviewRepository.findByCarId(carId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private ReviewDto convertToDto(Review review) {
        return new ReviewDto(
                review.getId(),
                review.getCar().getId(),
                review.getCar().getBrand(),
                review.getCar().getModel(),
                review.getUser().getId(),
                review.getUser().getFirstName() + " " + review.getUser().getLastName(),
                review.getRating(),
                review.getComment(),
                review.getCreatedAt()
        );
    }
}

