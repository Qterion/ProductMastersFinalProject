package com.productmasters.carrental.controller;

import com.productmasters.carrental.dto.CreateReviewRequest;
import com.productmasters.carrental.dto.ReviewDto;
import com.productmasters.carrental.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars/{carId}/reviews")
@Tag(name = "Reviews", description = "Отзывы на автомобили")
@SecurityRequirement(name = "bearerAuth")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping
    @Operation(summary = "Добавить отзыв", description = "Рейтинг от 1 до 5")
    public ResponseEntity<ReviewDto> createReview(
            @Parameter(description = "ID автомобиля", example = "1") @PathVariable Long carId,
            Authentication authentication,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @io.swagger.v3.oas.annotations.media.Content(
                            examples = @io.swagger.v3.oas.annotations.media.ExampleObject(value = """
                                    {
                                      "rating": 5,
                                      "comment": "Отличный автомобиль!"
                                    }
                                    """)))
            @Valid @RequestBody CreateReviewRequest request) {
        String email = authentication.getName();
        return ResponseEntity.ok(reviewService.createReview(carId, email, request));
    }

    @GetMapping
    @Operation(summary = "Получить отзывы на автомобиль")
    public ResponseEntity<List<ReviewDto>> getCarReviews(
            @Parameter(description = "ID автомобиля", example = "1") @PathVariable Long carId) {
        return ResponseEntity.ok(reviewService.getCarReviews(carId));
    }
}
