package com.carrental.car_rental.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carrental.car_rental.DTO.BookingRequest;
import com.carrental.car_rental.DTO.BookingResponse;
import com.carrental.car_rental.Entity.User;
import com.carrental.car_rental.Service.BookingService;
import com.carrental.car_rental.Utility.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bookings")
public class BookingController 
{
    private final BookingService bookingService;
 
    @Autowired
    public BookingController(BookingService bookingService) 
    {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BookingResponse>> rentCar(
            @Valid @RequestBody BookingRequest request,
            @AuthenticationPrincipal User currentUser) 
    {
        BookingResponse booking = bookingService.rentCar(request, currentUser);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Car booked successfully!", booking));
    }    
}
