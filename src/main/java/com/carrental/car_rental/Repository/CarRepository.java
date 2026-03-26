package com.carrental.car_rental.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carrental.car_rental.Entity.Car;
import com.carrental.car_rental.Entity.User;

public interface CarRepository extends JpaRepository<Car,Long>
{
    List<Car> findByAgency(User agency);
 
    boolean existsByVehicleNumber(String vehicleNumber);
 
    boolean existsByVehicleNumberAndIdNot(String vehicleNumber, Long id);
}
