package com.productmasters.carrental.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarDto {
    private Long id;
    private String brand;
    private String model;
    private Integer year;
    private String color;
    private String licensePlate;
    private BigDecimal dailyPrice;
    private Boolean available;
    private String description;
    private Long ownerId;
    private String ownerName;
    private LocalDateTime createdAt;
}

