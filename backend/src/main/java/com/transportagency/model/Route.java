package com.transportagency.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@Document(collection = "routes")
public class Route {
    @Id
    private String id;
    private String name;
    private String description;
    private String origin;
    private String destination;
    private List<String> waypoints; // Intermediate stops
    private double distance; // in kilometers
    private double estimatedDuration; // in minutes
    private double basePrice; // base fare
    private double pricePerKm; // additional fare per km
    private String status; // ACTIVE, INACTIVE, UNDER_CONSTRUCTION
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<String> vehicleIds; // Vehicles assigned to this route
    private int dailyTrips; // Number of trips per day on this route

    public Route(String name, String description, String origin, String destination, 
                 List<String> waypoints, double distance, double estimatedDuration, 
                 double basePrice, double pricePerKm, int dailyTrips) {
        this.name = name;
        this.description = description;
        this.origin = origin;
        this.destination = destination;
        this.waypoints = waypoints;
        this.distance = distance;
        this.estimatedDuration = estimatedDuration;
        this.basePrice = basePrice;
        this.pricePerKm = pricePerKm;
        this.status = "ACTIVE";
        this.dailyTrips = dailyTrips;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}