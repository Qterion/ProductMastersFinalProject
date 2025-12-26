package com.productmasters.carrental.dto;

import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateCarRequest {
    private String brand;
    private String model;
    private Integer year;
    private String color;
    private String licensePlate;
    @Positive(message = "Daily price must be positive")
    private BigDecimal dailyPrice;
    private Boolean available;
    private String description;
}

