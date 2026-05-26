package com.transportagency.repository;

import com.transportagency.model.Booking;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends MongoRepository<Booking, String> {
    Optional<Booking> findByBookingNumber(String bookingNumber);
    List<Booking> findByCustomerId(String customerId);
    List<Booking> findByVehicleId(String vehicleId);
    List<Booking> findByTripId(String tripId);
    List<Booking> findByStatus(String status);
    List<Booking> findByPaymentStatus(String paymentStatus);
    List<Booking> findByScheduledDateTimeBetween(LocalDateTime start, LocalDateTime end);
    List<Booking> findByScheduledDateTimeAfter(LocalDateTime dateTime);
    
    @Query("{'status': ?0, 'scheduledDateTime': {$gte: ?1, $lte: ?2}}")
    List<Booking> findByStatusAndScheduledTimeRange(String status, LocalDateTime start, LocalDateTime end);
    
    List<Booking> findByCustomerIdAndStatus(String customerId, String status);
}