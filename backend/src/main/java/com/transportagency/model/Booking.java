package com.transportagency.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Document(collection = "bookings")
public class Booking {
    @Id
    private String id;
    private String customerId;
    private String tripId;
    private String vehicleId;
    private String bookingNumber; // Unique booking identifier
    private LocalDateTime bookingDate;
    private LocalDateTime scheduledDateTime;
    private LocalDateTime pickupDateTime;
    private LocalDateTime dropoffDateTime;
    private int numberOfPassengers;
    private double totalPrice;
    private String pickupLocation;
    private String dropoffLocation;
    private String pickupAddress;
    private String dropoffAddress;
    private String status; // PENDING, CONFIRMED, IN_PROGRESS, COMPLETED, CANCELLED
    private String paymentStatus; // PENDING, PAID, PARTIALLY_PAID, REFUNDED
    private String specialRequests;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Booking(String customerId, String tripId, String vehicleId, 
                   LocalDateTime scheduledDateTime, int numberOfPassengers, 
                   double totalPrice, String pickupLocation, String dropoffLocation) {
        this.customerId = customerId;
        this.tripId = tripId;
        this.vehicleId = vehicleId;
        this.bookingNumber = generateBookingNumber();
        this.bookingDate = LocalDateTime.now();
        this.scheduledDateTime = scheduledDateTime;
        this.numberOfPassengers = numberOfPassengers;
        this.totalPrice = totalPrice;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.status = "PENDING";
        this.paymentStatus = "PENDING";
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    private String generateBookingNumber() {
        return "BK" + System.currentTimeMillis() + String.format("%04d", (int)(Math.random() * 10000));
    }
}