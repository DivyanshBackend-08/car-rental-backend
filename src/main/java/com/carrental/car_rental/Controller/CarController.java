package com.carrental.car_rental.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carrental.car_rental.DTO.CarRequest;
import com.carrental.car_rental.DTO.CarResponse;
import com.carrental.car_rental.Entity.User;
import com.carrental.car_rental.Service.CarService;
import com.carrental.car_rental.Utility.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cars")
public class CarController 
{
    private final CarService carService;
    
    @Autowired
    public CarController(CarService carService) 
    {
        this.carService = carService;
    }
 
    @GetMapping
    public ResponseEntity<ApiResponse<List<CarResponse>>> getAllCars() 
    {
        List<CarResponse> cars = carService.getAllCars();
        return ResponseEntity.ok(
                ApiResponse.success("Cars fetched successfully", cars));
    }
 
    @PostMapping
    public ResponseEntity<ApiResponse<CarResponse>> addCar(
            @Valid @RequestBody CarRequest request,
            @AuthenticationPrincipal User currentUser) 
    {
        CarResponse car = carService.addCar(request, currentUser);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Car added successfully", car));
    }
 
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CarResponse>> editCar(
            @PathVariable Long id,
            @Valid @RequestBody CarRequest request,
            @AuthenticationPrincipal User currentUser) 
    {
        CarResponse car = carService.editCar(id, request, currentUser);
        return ResponseEntity.ok(ApiResponse.success("Car updated successfully", car));
    }    
}
