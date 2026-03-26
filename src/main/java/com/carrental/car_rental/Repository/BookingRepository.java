package com.carrental.car_rental.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.carrental.car_rental.Entity.Booking;
import com.carrental.car_rental.Entity.User;

public interface BookingRepository extends JpaRepository<Booking, Long>
{
    
    @Query("SELECT b FROM Booking b WHERE b.car.agency = :agency")
    List<Booking> findByCarAgency(@Param("agency") User agency);
 
    @Query("""
        SELECT COUNT(b) > 0 FROM Booking b
        WHERE b.car.id = :carId
        AND b.startDate <= :newEndDate
        AND FUNCTION('ADDDATE', b.startDate, b.numberOfDays - 1) >= :startDate
        """)
    boolean existsOverlappingBooking(
            @Param("carId") Long carId,
            @Param("startDate") LocalDate startDate,
            @Param("newEndDate") LocalDate newEndDate
    );
}
