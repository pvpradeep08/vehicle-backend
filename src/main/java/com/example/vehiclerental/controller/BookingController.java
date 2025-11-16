package com.example.vehiclerental.controller;

import com.example.vehiclerental.dto.BookingRequest;
import com.example.vehiclerental.model.Booking;
import com.example.vehiclerental.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/add")
    public ResponseEntity<Booking> createBooking(@RequestBody BookingRequest bookingRequest) {
        Booking savedBooking = bookingService.createBooking(bookingRequest);
        return ResponseEntity.ok(savedBooking);
    }
//    @GetMapping("/user/{userId}")
//    public ResponseEntity<List<Booking>> getBookingsByUser(@PathVariable Long userId){
//        return ResponseEntity.ok(bookingService.getBookingsByUser(userId));
//    }


    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>>  getUserBookings(@PathVariable Long userId) {
        return ResponseEntity.ok(bookingService. getUserBookings(userId));
    }


    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }
}
