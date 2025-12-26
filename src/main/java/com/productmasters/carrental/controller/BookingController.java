package com.productmasters.carrental.controller;

import com.productmasters.carrental.dto.BookingDto;
import com.productmasters.carrental.dto.CreateBookingRequest;
import com.productmasters.carrental.dto.UpdateBookingStatusRequest;
import com.productmasters.carrental.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
@Tag(name = "Bookings", description = "Управление бронированиями")
@SecurityRequirement(name = "bearerAuth")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    @Operation(summary = "Создать бронирование")
    public ResponseEntity<BookingDto> createBooking(
            Authentication authentication,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @io.swagger.v3.oas.annotations.media.Content(
                            examples = @io.swagger.v3.oas.annotations.media.ExampleObject(value = """
                                    {
                                      "carId": 1,
                                      "startDate": "2024-02-01",
                                      "endDate": "2024-02-05",
                                      "notes": "Нужна машина для поездки"
                                    }
                                    """)))
            @Valid @RequestBody CreateBookingRequest request) {
        String email = authentication.getName();
        return ResponseEntity.ok(bookingService.createBooking(email, request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить бронирование по ID")
    public ResponseEntity<BookingDto> getBookingById(
            @Parameter(description = "ID бронирования", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Изменить статус бронирования", description = "Только для OWNER. Статусы: PENDING, CONFIRMED, ACTIVE, COMPLETED, CANCELLED")
    @PreAuthorize("hasRole('OWNER') or hasRole('ADMIN')")
    public ResponseEntity<BookingDto> updateBookingStatus(
            @Parameter(description = "ID бронирования") @PathVariable Long id,
            Authentication authentication,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @io.swagger.v3.oas.annotations.media.Content(
                            examples = @io.swagger.v3.oas.annotations.media.ExampleObject(value = """
                                    {
                                      "status": "CONFIRMED"
                                    }
                                    """)))
            @Valid @RequestBody UpdateBookingStatusRequest request) {
        String email = authentication.getName();
        return ResponseEntity.ok(bookingService.updateBookingStatus(id, email, request));
    }
}
