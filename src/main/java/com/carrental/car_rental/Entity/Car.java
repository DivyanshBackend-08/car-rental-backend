package com.carrental.car_rental.Entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cars")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Car 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agency_id", nullable = false)
    private User agency;
 
    @Column(name = "vehicle_model", nullable = false, length = 100)
    private String vehicleModel;
 
    @Column(name = "vehicle_number", nullable = false, unique = true, length = 50)
    private String vehicleNumber; // e.g., "MP-09-AB-1234" — must be unique
 
    @Column(name = "seating_capacity", nullable = false)
    private Integer seatingCapacity;
 
    @Column(name = "rent_per_day", nullable = false, precision = 10, scale = 2)
    private BigDecimal rentPerDay;   
}
