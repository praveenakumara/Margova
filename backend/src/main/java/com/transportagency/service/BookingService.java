package com.transportagency.service;

import com.transportagency.model.Booking;
import com.transportagency.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> getBookingById(String id) {
        return bookingRepository.findById(id);
    }

    public Optional<Booking> getBookingByBookingNumber(String bookingNumber) {
        return bookingRepository.findByBookingNumber(bookingNumber);
    }

    public Booking createBooking(Booking booking) {
        booking.setCreatedAt(LocalDateTime.now());
        booking.setUpdatedAt(LocalDateTime.now());
        return bookingRepository.save(booking);
    }

    public Optional<Booking> updateBooking(String id, Booking bookingDetails) {
        return bookingRepository.findById(id).map(booking -> {
            booking.setCustomerId(bookingDetails.getCustomerId());
            booking.setTripId(bookingDetails.getTripId());
            booking.setVehicleId(bookingDetails.getVehicleId());
            booking.setScheduledDateTime(bookingDetails.getScheduledDateTime());
            booking.setPickupDateTime(bookingDetails.getPickupDateTime());
            booking.setDropoffDateTime(bookingDetails.getDropoffDateTime());
            booking.setNumberOfPassengers(bookingDetails.getNumberOfPassengers());
            booking.setTotalPrice(bookingDetails.getTotalPrice());
            booking.setPickupLocation(bookingDetails.getPickupLocation());
            booking.setDropoffLocation(bookingDetails.getDropoffLocation());
            booking.setPickupAddress(bookingDetails.getPickupAddress());
            booking.setDropoffAddress(bookingDetails.getDropoffAddress());
            booking.setStatus(bookingDetails.getStatus());
            booking.setPaymentStatus(bookingDetails.getPaymentStatus());
            booking.setSpecialRequests(bookingDetails.getSpecialRequests());
            booking.setNotes(bookingDetails.getNotes());
            booking.setUpdatedAt(LocalDateTime.now());
            return bookingRepository.save(booking);
        });
    }

    public boolean deleteBooking(String id) {
        return bookingRepository.findById(id).map(booking -> {
            bookingRepository.delete(booking);
            return true;
        }).orElse(false);
    }

    public List<Booking> getBookingsByCustomerId(String customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    public List<Booking> getBookingsByStatus(String status) {
        return bookingRepository.findByStatus(status);
    }

    public List<Booking> getBookingsByPaymentStatus(String paymentStatus) {
        return bookingRepository.findByPaymentStatus(paymentStatus);
    }

    public List<Booking> getBookingsByScheduledTimeRange(LocalDateTime start, LocalDateTime end) {
        return bookingRepository.findByScheduledDateTimeBetween(start, end);
    }

    public List<Booking> getTodaysBookings() {
        LocalDateTime startOfDay = LocalDateTime.now().toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        return bookingRepository.findByScheduledDateTimeBetween(startOfDay, endOfDay);
    }

    public Optional<Booking> confirmBooking(String id) {
        return bookingRepository.findById(id).map(booking -> {
            if ("PENDING".equals(booking.getStatus())) {
                booking.setStatus("CONFIRMED");
                booking.setPaymentStatus("PAID");
                booking.setUpdatedAt(LocalDateTime.now());
                return bookingRepository.save(booking);
            }
            return booking;
        });
    }

    public Optional<Booking> cancelBooking(String id) {
        return bookingRepository.findById(id).map(booking -> {
            if ("PENDING".equals(booking.getStatus()) || "CONFIRMED".equals(booking.getStatus())) {
                booking.setStatus("CANCELLED");
                booking.setPaymentStatus("REFUNDED");
                booking.setUpdatedAt(LocalDateTime.now());
                return bookingRepository.save(booking);
            }
            return booking;
        });
    }

    public Optional<Booking> updatePaymentStatus(String id, String paymentStatus) {
        return bookingRepository.findById(id).map(booking -> {
            booking.setPaymentStatus(paymentStatus);
            booking.setUpdatedAt(LocalDateTime.now());
            return bookingRepository.save(booking);
        });
    }

    public List<Booking> getBookingsByCustomerAndStatus(String customerId, String status) {
        return bookingRepository.findByCustomerIdAndStatus(customerId, status);
    }
}