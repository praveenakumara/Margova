package com.transportagency.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Document(collection = "vehicles")
public class Vehicle {
    @Id
    private String id;
    private String licensePlate;
    private String make;
    private String model;
    private int year;
    private String type; // BUS, TRUCK, VAN, CAR etc.
    private int capacity; // Number of passengers
    private String status; // AVAILABLE, IN_TRANSIT, MAINTENANCE, OUT_OF_SERVICE
    private String driverId;
    private LocalDateTime lastMaintenanceDate;
    private LocalDateTime nextMaintenanceDate;
    private double currentOdometer;
    private double fuelLevel; // Percentage
    private double latitude;
    private double longitude;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Vehicle(String licensePlate, String make, String model, int year, 
                   String type, int capacity, String driverId) {
        this.licensePlate = licensePlate;
        this.make = make;
        this.model = model;
        this.year = year;
        this.type = type;
        this.capacity = capacity;
        this.status = "AVAILABLE";
        this.driverId = driverId;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.fuelLevel = 100.0;
        this.currentOdometer = 0.0;
        this.latitude = 0.0;
        this.longitude = 0.0;
    }
}