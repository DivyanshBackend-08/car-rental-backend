package com.carrental.car_rental.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.carrental.car_rental.DTO.BookingRequest;
import com.carrental.car_rental.DTO.BookingResponse;
import com.carrental.car_rental.Entity.Booking;
import com.carrental.car_rental.Entity.Car;
import com.carrental.car_rental.Entity.User;
import com.carrental.car_rental.Exception.BadRequestException;
import com.carrental.car_rental.Repository.BookingRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingService {
        private final BookingRepository bookingRepository;
        private final CarService carService;

        public BookingResponse rentCar(BookingRequest request, User customer) 
        {
                Car car = carService.findCarById(request.getCarId());

                LocalDate endDate = request.getStartDate().plusDays(request.getNumberOfDays() - 1);

                boolean isOverlapping = bookingRepository.existsOverlappingBooking(
                                car.getId(),
                                request.getStartDate(),
                                endDate);
                if (isOverlapping) {
                        throw new BadRequestException(
                                        "Car is already booked for selected dates. Please choose different dates.");
                }


                BigDecimal totalCost = car.getRentPerDay()
                                .multiply(BigDecimal.valueOf(request.getNumberOfDays()));

                Booking booking = Booking.builder()
                                .car(car)
                                .customer(customer)
                                .startDate(request.getStartDate())
                                .numberOfDays(request.getNumberOfDays())
                                .totalCost(totalCost)
                                .build();

                Booking saved = bookingRepository.save(booking);

                return mapToResponse(saved);
        }

        public List<BookingResponse> getAgencyBookings(User agency) 
        {
                return bookingRepository.findByCarAgency(agency)
                                .stream()
                                .map(this::mapToResponse)
                                .collect(Collectors.toList());
        }

        private BookingResponse mapToResponse(Booking booking) 
        {
                return BookingResponse.builder()
                                .bookingId(booking.getId())
                                .carId(booking.getCar().getId())
                                .vehicleModel(booking.getCar().getVehicleModel())
                                .vehicleNumber(booking.getCar().getVehicleNumber())
                                .customerId(booking.getCustomer().getId())
                                .customerName(booking.getCustomer().getName())
                                .customerEmail(booking.getCustomer().getEmail())
                                .startDate(booking.getStartDate())
                                .numberOfDays(booking.getNumberOfDays())
                                .totalCost(booking.getTotalCost())
                                .createdAt(booking.getCreatedAt())
                                .build();
        }
}
