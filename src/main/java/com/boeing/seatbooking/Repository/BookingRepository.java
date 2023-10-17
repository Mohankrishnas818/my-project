package com.boeing.seatbooking.Repository;


import com.boeing.seatbooking.Entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {
    // You can add custom query methods here if needed
}
