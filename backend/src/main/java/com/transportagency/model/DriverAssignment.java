package com.transportagency.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Document(collection = "driver_assignments")
public class DriverAssignment {
    @Id
    private String id;
    private String driverId;
    private String tripId;
    private String vehicleId;
    private String routeId;
    private LocalDateTime assignedAt;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status; // ASSIGNED, CHECKED_IN, CHECKED_OUT, COMPLETED, CANCELLED
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public DriverAssignment(String driverId, String tripId, String vehicleId, String routeId,
                            LocalDateTime startTime, LocalDateTime endTime) {
        this.driverId = driverId;
        this.tripId = tripId;
        this.vehicleId = vehicleId;
        this.routeId = routeId;
        this.assignedAt = LocalDateTime.now();
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = "ASSIGNED";
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}
