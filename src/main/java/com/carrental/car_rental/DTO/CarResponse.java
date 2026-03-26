package com.carrental.car_rental.DTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor

public class CarResponse 
{
    private Long id;
    private String vehicleModel;
    private String vehicleNumber;
    private Integer seatingCapacity;
    private BigDecimal rentPerDay;
    private Long agencyId;
    private String agencyName;    
}
