package com.ticket.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
@Entity
@Table(name = "bookings")
public class Booking {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String customerName;
   private String movieName;
   private String seatNumber;
   private String bookingDate;
   public Booking() {
   }
   public Booking(Long id, String customerName, String movieName,
                  String seatNumber, String bookingDate) {
this.id = id;
       this.customerName = customerName;
       this.movieName = movieName;
       this.seatNumber = seatNumber;
       this.bookingDate = bookingDate;
   }
   public Long getId() {
       return id;
   }
   public void setId(Long id) {
this.id = id;
   }
   public String getCustomerName() {
       return customerName;
   }
   public void setCustomerName(String customerName) {
       this.customerName = customerName;
   }
   public String getMovieName() {
       return movieName;
   }
   public void setMovieName(String movieName) {
       this.movieName = movieName;
   }
   public String getSeatNumber() {
       return seatNumber;
   }
   public void setSeatNumber(String seatNumber) {
       this.seatNumber = seatNumber;
   }
   public String getBookingDate() {
       return bookingDate;
   }
   public void setBookingDate(String bookingDate) {
       this.bookingDate = bookingDate;
   }
}