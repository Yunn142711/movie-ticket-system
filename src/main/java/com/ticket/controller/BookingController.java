package com.ticket.controller;
import com.ticket.entity.Booking;
import com.ticket.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
   @Autowired
   private BookingService bookingService;
   // GET all bookings
   @GetMapping
   public List<Booking> getAllBookings() {
       return bookingService.getAllBookings();
   }
   // GET booking by ID
   @GetMapping("/{id}")
   public Optional<Booking> getBookingById(@PathVariable Long id) {
       return bookingService.getBookingById(id);
   }
   // POST new booking
   @PostMapping
   public Booking createBooking(@RequestBody Booking booking) {
       return bookingService.saveBooking(booking);
   }
   // PUT update booking
   @PutMapping("/{id}")
   public Booking updateBooking(@PathVariable Long id,
                                @RequestBody Booking booking) {
       return bookingService.updateBooking(id, booking);
   }
   // DELETE booking
   @DeleteMapping("/{id}")
   public void deleteBooking(@PathVariable Long id) {
       bookingService.deleteBooking(id);
   }
}
