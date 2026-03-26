package com.carrental.car_rental.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.carrental.car_rental.DTO.CarRequest;
import com.carrental.car_rental.DTO.CarResponse;
import com.carrental.car_rental.Entity.Car;
import com.carrental.car_rental.Entity.User;
import com.carrental.car_rental.Exception.BadRequestException;
import com.carrental.car_rental.Exception.ResourceNotFoundException;
import com.carrental.car_rental.Exception.UnauthorizedException;
import com.carrental.car_rental.Repository.CarRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CarService 
{
    private final CarRepository carRepository;
 
    public CarResponse addCar(CarRequest request, User agency) 
    {
        if (carRepository.existsByVehicleNumber(request.getVehicleNumber())) {
            throw new BadRequestException(
                "Vehicle number '" + request.getVehicleNumber() + "' is already registered");
        }
 
        Car car = Car.builder()
                .agency(agency)
                .vehicleModel(request.getVehicleModel())
                .vehicleNumber(request.getVehicleNumber().toUpperCase()) // normalize -> uppercase
                .seatingCapacity(request.getSeatingCapacity())
                .rentPerDay(request.getRentPerDay())
                .build();
 
        Car saved = carRepository.save(car);
        return mapToResponse(saved);
    }
 
    public CarResponse editCar(Long carId, CarRequest request, User agency) 
    {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " + carId));
 
    
        if (!car.getAgency().getId().equals(agency.getId())) {
            throw new UnauthorizedException("You can only edit your own cars");
        }
 
        if (carRepository.existsByVehicleNumberAndIdNot(request.getVehicleNumber(), carId)) {
            throw new BadRequestException(
                "Vehicle number '" + request.getVehicleNumber() + "' is already in use");
        }
 
        car.setVehicleModel(request.getVehicleModel());
        car.setVehicleNumber(request.getVehicleNumber().toUpperCase());
        car.setSeatingCapacity(request.getSeatingCapacity());
        car.setRentPerDay(request.getRentPerDay());
 
        Car updated = carRepository.save(car);
        return mapToResponse(updated);
    }
 
    public List<CarResponse> getAllCars() 
    {
        return carRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
 
    public List<CarResponse> getCarsByAgency(User agency) 
    {
        return carRepository.findByAgency(agency)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
 
    public Car findCarById(Long carId) 
    {
        return carRepository.findById(carId)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " + carId));
    }
 
    private CarResponse mapToResponse(Car car) 
    {
        return CarResponse.builder()
                .id(car.getId())
                .vehicleModel(car.getVehicleModel())
                .vehicleNumber(car.getVehicleNumber())
                .seatingCapacity(car.getSeatingCapacity())
                .rentPerDay(car.getRentPerDay())
                .agencyId(car.getAgency().getId())
                .agencyName(car.getAgency().getName())
                .build();
    }    
}
