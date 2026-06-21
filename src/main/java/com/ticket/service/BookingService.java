package com.ticket.service;
import com.ticket.entity.Booking;
import com.ticket.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class BookingService {
   @Autowired
   private BookingRepository bookingRepository;
   // Get all bookings
   public List<Booking> getAllBookings() {
       return bookingRepository.findAll();
   }
   // Get booking by ID
   public Optional<Booking> getBookingById(Long id) {
       return bookingRepository.findById(id);
   }
   // Save new booking
   public Booking saveBooking(Booking booking) {
       return bookingRepository.save(booking);
   }
   // Update booking
   public Booking updateBooking(Long id, Booking bookingDetails) {
       Booking booking = bookingRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Booking not found"));
       booking.setCustomerName(bookingDetails.getCustomerName());
       booking.setMovieName(bookingDetails.getMovieName());
       booking.setSeatNumber(bookingDetails.getSeatNumber());
       booking.setBookingDate(bookingDetails.getBookingDate());
       return bookingRepository.save(booking);
   }
   // Delete booking
   public void deleteBooking(Long id) {
       bookingRepository.deleteById(id);
   }
}
