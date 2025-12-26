package com.productmasters.carrental.controller;

import com.productmasters.carrental.dto.BookingDto;
import com.productmasters.carrental.dto.UpdateUserRequest;
import com.productmasters.carrental.dto.UserDto;
import com.productmasters.carrental.service.BookingService;
import com.productmasters.carrental.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Tag(name = "Users", description = "Управление профилем пользователя")
@SecurityRequirement(name = "bearerAuth")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/me")
    @Operation(summary = "Получить текущего пользователя")
    public ResponseEntity<UserDto> getCurrentUser(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(userService.getCurrentUser(email));
    }

    @PutMapping("/me")
    @Operation(summary = "Обновить данные пользователя")
    public ResponseEntity<UserDto> updateCurrentUser(
            Authentication authentication,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @io.swagger.v3.oas.annotations.media.Content(
                            examples = @io.swagger.v3.oas.annotations.media.ExampleObject(value = """
                                    {
                                      "firstName": "Новое имя",
                                      "lastName": "Новая фамилия",
                                      "phoneNumber": "+7 (999) 999-99-99"
                                    }
                                    """)))
            @Valid @RequestBody UpdateUserRequest request) {
        String email = authentication.getName();
        return ResponseEntity.ok(userService.updateCurrentUser(email, request));
    }

    @DeleteMapping("/me")
    @Operation(summary = "Удалить аккаунт")
    public ResponseEntity<String> deleteCurrentUser(Authentication authentication) {
        String email = authentication.getName();
        userService.deleteCurrentUser(email);
        return ResponseEntity.ok("Account deleted successfully");
    }

    @GetMapping("/me/bookings")
    @Operation(summary = "Получить мои бронирования")
    public ResponseEntity<List<BookingDto>> getUserBookings(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(bookingService.getUserBookings(email));
    }
}
