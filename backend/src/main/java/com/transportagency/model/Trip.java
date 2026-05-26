package com.transportagency.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@Document(collection = "trips")
public class Trip {
    @Id
    private String id;
    private String routeId;
    private String vehicleId;
    private String driverId;
    private String tripNumber; // Trip identifier for the day
    private LocalDateTime scheduledStartTime;
    private LocalDateTime scheduledEndTime;
    private LocalDateTime actualStartTime;
    private LocalDateTime actualEndTime;
    private String status; // SCHEDULED, IN_PROGRESS, COMPLETED, CANCELLED, DELAYED
    private int passengerCount;
    private double actualDistance;
    private double actualDuration;
    private double fuelConsumed;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Trip(String routeId, String vehicleId, String driverId, String tripNumber,
                LocalDateTime scheduledStartTime, LocalDateTime scheduledEndTime, int passengerCount) {
        this.routeId = routeId;
        this.vehicleId = vehicleId;
        this.driverId = driverId;
        this.tripNumber = tripNumber;
        this.scheduledStartTime = scheduledStartTime;
        this.scheduledEndTime = scheduledEndTime;
        this.status = "SCHEDULED";
        this.passengerCount = passengerCount;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}