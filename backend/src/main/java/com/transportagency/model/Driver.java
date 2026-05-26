package com.transportagency.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Document(collection = "drivers")
public class Driver {
    @Id
    private String id;
    private String name;
    private String email;
    private String phone;
    private String licenseNumber;
    private String licenseType; // HEAVY, LIGHT, COMMERCIAL, etc.
    private String status; // AVAILABLE, ON_TRIP, OFF_DUTY, SUSPENDED
    private String assignedVehicleId;
    private String address;
    private LocalDateTime hireDate;
    private LocalDateTime dateOfBirth;
    private double rating;
    private int totalTrips;
    private double totalEarnings;
    private String emergencyContact;
    private String emergencyPhone;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Driver(String name, String email, String phone, String licenseNumber, String licenseType) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.licenseNumber = licenseNumber;
        this.licenseType = licenseType;
        this.status = "AVAILABLE";
        this.rating = 5.0;
        this.totalTrips = 0;
        this.totalEarnings = 0.0;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}
