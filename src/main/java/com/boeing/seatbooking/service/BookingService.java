package com.boeing.seatbooking.service;

import com.boeing.seatbooking.Entity.Booking;
import com.boeing.seatbooking.Repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // Get booking by ID
    public Booking getBookingById(int id) {
        return bookingRepository.findById(id).orElse(null);
    }

    // Save booking
    public void saveBooking(Booking booking) {
        bookingRepository.save(booking);
    }

    // Update booking
    public void updateBooking(Booking booking) {
        bookingRepository.save(booking);
    }

    // Delete booking by ID
    public void deleteBookingById(int id) {
        bookingRepository.deleteById(id);
    }
}