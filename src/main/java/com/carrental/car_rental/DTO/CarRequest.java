package com.carrental.car_rental.DTO;

import java.math.BigDecimal;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CarRequest 
{
    @NotBlank(message = "Vehicle model is required")
    private String vehicleModel;
 
    @NotBlank(message = "Vehicle number is required")
    @Pattern(regexp = "^[A-Z]{2}-\\d{2}-[A-Z]{2}-\\d{4}$",
             message = "Vehicle number format: XX-00-XX-0000 (e.g., MP-09-AB-1234)")
    private String vehicleNumber;
 
    @NotNull(message = "Seating capacity is required")
    @Min(value = 1, message = "Seating capacity must be at least 1")
    @Max(value = 50, message = "Seating capacity cannot exceed 50")
    private Integer seatingCapacity;
 
    @NotNull(message = "Rent per day is required")
    @DecimalMin(value = "1.0", message = "Rent per day must be at least 1")
    private BigDecimal rentPerDay;
}