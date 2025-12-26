package com.productmasters.carrental.dto;

import com.productmasters.carrental.model.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingDto {
    private Long id;
    private Long carId;
    private String carBrand;
    private String carModel;
    private Long clientId;
    private String clientName;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal totalPrice;
    private BookingStatus status;
    private String notes;
    private LocalDateTime createdAt;
}

