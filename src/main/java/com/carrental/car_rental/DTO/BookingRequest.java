package com.carrental.car_rental.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingRequest 
{
    @NotNull(message = "Car ID is required")
    private Long carId;
 
    @NotNull(message = "Start date is required")
    @FutureOrPresent(message = "Start date cannot be in the past")
    private LocalDate startDate;
 
    @NotNull(message = "Number of days is required")
    @Min(value = 1, message = "Minimum rental is 1 day")
    @Max(value = 30, message = "Maximum rental is 30 days")
    private Integer numberOfDays;
}
