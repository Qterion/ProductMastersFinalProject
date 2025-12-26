package com.productmasters.carrental.controller;

import com.productmasters.carrental.dto.CarDto;
import com.productmasters.carrental.dto.CreateCarRequest;
import com.productmasters.carrental.dto.UpdateCarRequest;
import com.productmasters.carrental.service.CarService;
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

import java.util.List;

@RestController
@RequestMapping("/cars")
@Tag(name = "Cars", description = "Управление автомобилями")
@SecurityRequirement(name = "bearerAuth")
public class CarController {

    @Autowired
    private CarService carService;

    @PostMapping
    @Operation(summary = "Добавить автомобиль", description = "Только для OWNER и ADMIN")
    @PreAuthorize("hasRole('OWNER') or hasRole('ADMIN')")
    public ResponseEntity<CarDto> createCar(
            Authentication authentication,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @io.swagger.v3.oas.annotations.media.Content(
                            examples = @io.swagger.v3.oas.annotations.media.ExampleObject(value = """
                                    {
                                      "brand": "Tesla",
                                      "model": "Model 3",
                                      "year": 2023,
                                      "color": "Белый",
                                      "licensePlate": "ТЕСТ001",
                                      "dailyPrice": 7000.00,
                                      "description": "Электромобиль"
                                    }
                                    """)))
            @Valid @RequestBody CreateCarRequest request) {
        String email = authentication.getName();
        return ResponseEntity.ok(carService.createCar(email, request));
    }

    @GetMapping
    @Operation(summary = "Список доступных автомобилей")
    public ResponseEntity<List<CarDto>> getAllCars() {
        return ResponseEntity.ok(carService.getAllCars());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить автомобиль по ID")
    public ResponseEntity<CarDto> getCarById(
            @Parameter(description = "ID автомобиля", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(carService.getCarById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить автомобиль", description = "Только для владельца автомобиля")
    @PreAuthorize("hasRole('OWNER') or hasRole('ADMIN')")
    public ResponseEntity<CarDto> updateCar(
            @Parameter(description = "ID автомобиля") @PathVariable Long id,
            Authentication authentication,
            @Valid @RequestBody UpdateCarRequest request) {
        String email = authentication.getName();
        return ResponseEntity.ok(carService.updateCar(id, email, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить автомобиль", description = "Только для владельца автомобиля")
    @PreAuthorize("hasRole('OWNER') or hasRole('ADMIN')")
    public ResponseEntity<String> deleteCar(
            @Parameter(description = "ID автомобиля") @PathVariable Long id,
            Authentication authentication) {
        String email = authentication.getName();
        carService.deleteCar(id, email);
        return ResponseEntity.ok("Car deleted successfully");
    }
}
