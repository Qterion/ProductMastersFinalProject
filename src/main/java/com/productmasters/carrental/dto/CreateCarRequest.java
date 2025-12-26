package com.productmasters.carrental.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateCarRequest {
    @NotBlank(message = "Brand is required")
    private String brand;

    @NotBlank(message = "Model is required")
    private String model;

    @NotNull(message = "Year is required")
    @Positive(message = "Year must be positive")
    private Integer year;

    @NotBlank(message = "Color is required")
    private String color;

    @NotBlank(message = "License plate is required")
    private String licensePlate;

    @NotNull(message = "Daily price is required")
    @Positive(message = "Daily price must be positive")
    private BigDecimal dailyPrice;

    private String description;
}

