package com.carrental.car_rental.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carrental.car_rental.DTO.BookingResponse;
import com.carrental.car_rental.DTO.CarResponse;
import com.carrental.car_rental.Entity.User;
import com.carrental.car_rental.Service.BookingService;
import com.carrental.car_rental.Service.CarService;
import com.carrental.car_rental.Utility.ApiResponse;

@RestController
@RequestMapping("/api/agency")
public class AgencyController 
{
        private final BookingService bookingService;
        private final CarService carService;

        @Autowired
        public AgencyController(BookingService bookingService, CarService carService) 
        {
                this.bookingService = bookingService;
                this.carService = carService;
        }
 
        @GetMapping("/bookings")
        public ResponseEntity<ApiResponse<List<BookingResponse>>> getMyBookings(
            @AuthenticationPrincipal User currentUser) 
        {
                List<BookingResponse> bookings = bookingService.getAgencyBookings(currentUser);
                return ResponseEntity.ok(
                ApiResponse.success("Bookings fetched successfully", bookings));
        }
 
        @GetMapping("/cars")
        public ResponseEntity<ApiResponse<List<CarResponse>>> getMyCars(
        @AuthenticationPrincipal User currentUser) 
        {
               List<CarResponse> cars = carService.getCarsByAgency(currentUser);
                return ResponseEntity.ok(
                ApiResponse.success("Cars fetched successfully", cars));
        }          
}
