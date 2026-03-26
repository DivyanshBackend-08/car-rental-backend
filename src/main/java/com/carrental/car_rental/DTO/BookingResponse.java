package com.carrental.car_rental.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class BookingResponse 
{
    private Long bookingId;
 
    // Car details
    private Long carId;
    private String vehicleModel;
    private String vehicleNumber;
 
    // Customer details (shown to agency)
    private Long customerId;
    private String customerName;
    private String customerEmail;
 
    // Booking details
    private LocalDate startDate;
    private Integer numberOfDays;
    private BigDecimal totalCost;
    private LocalDateTime createdAt;
}
