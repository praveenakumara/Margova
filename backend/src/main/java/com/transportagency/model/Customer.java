package com.transportagency.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Document(collection = "customers")
public class Customer {
    @Id
    private String id;
    private String customerNumber; // Unique customer identifier
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private String customerType; // INDIVIDUAL, CORPORATE, GOVERNMENT
    private String companyName; // For corporate customers
    private String taxId; // Tax identification number
    private LocalDateTime sinceDate; // Customer since date
    private int totalBookings;
    private double totalSpent;
    private boolean isActive;
    private LocalDateTime lastBookingDate;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Customer(String firstName, String lastName, String email, String phone,
                    String address, String city, String state, String zipCode, String country) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.country = country;
        this.customerNumber = generateCustomerNumber();
        this.customerType = "INDIVIDUAL";
        this.isActive = true;
        this.totalBookings = 0;
        this.totalSpent = 0.0;
        this.sinceDate = LocalDateTime.now();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    private String generateCustomerNumber() {
        return "CUST" + System.currentTimeMillis() + String.format("%04d", (int)(Math.random() * 10000));
    }
}