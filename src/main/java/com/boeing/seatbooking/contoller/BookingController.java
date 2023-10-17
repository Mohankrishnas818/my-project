package com.boeing.seatbooking.contoller;

import com.boeing.seatbooking.Entity.Booking;
import com.boeing.seatbooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // Get booking by ID
    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable int id) {
        return bookingService.getBookingById(id);
    }

    // Create new booking
    @PostMapping("/")
    public void createBooking(@RequestBody Booking booking) {
        bookingService.saveBooking(booking);
    }

    // Update booking
    @PutMapping("/")
    public void updateBooking(@RequestBody Booking booking) {
        bookingService.updateBooking(booking);
    }

    // Delete booking by ID
    @DeleteMapping("/{id}")
    public void deleteBookingById(@PathVariable int id) {
        bookingService.deleteBookingById(id);
    }
}