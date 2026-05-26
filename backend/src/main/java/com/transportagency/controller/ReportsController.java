package com.transportagency.controller;

import com.transportagency.model.Booking;
import com.transportagency.model.Trip;
import com.transportagency.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:3000")
public class ReportsController {

    @Autowired
    private VehicleService vehicleService;
    
    @Autowired
    private TripService tripService;
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private CustomerService customerService;

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getSummary() {
        try {
            Map<String, Object> summary = new HashMap<>();
            
            // Vehicle statistics
            long totalVehicles = vehicleService.getAllVehicles().size();
            long availableVehicles = vehicleService.getAvailableVehicles().size();
            
            // Trip statistics
            long todaysTrips = tripService.getTodaysTrips().size();
            long activeTrips = tripService.getTripsByStatus("IN_PROGRESS").size();
            
            // Booking statistics
            long todaysBookings = bookingService.getTodaysBookings().size();
            long confirmedBookings = bookingService.getBookingsByStatus("CONFIRMED").size();
            
            // Customer statistics
            long totalCustomers = customerService.getAllCustomers().size();
            long activeCustomers = customerService.getActiveCustomers().size();
            
            summary.put("totalVehicles", totalVehicles);
            summary.put("availableVehicles", availableVehicles);
            summary.put("todaysTrips", todaysTrips);
            summary.put("activeTrips", activeTrips);
            summary.put("todaysBookings", todaysBookings);
            summary.put("confirmedBookings", confirmedBookings);
            summary.put("totalCustomers", totalCustomers);
            summary.put("activeCustomers", activeCustomers);
            
            return ResponseEntity.ok(summary);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/revenue")
    public ResponseEntity<Map<String, Object>> getRevenue(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        try {
            Map<String, Object> revenueData = new HashMap<>();
            
            if (start == null) {
                start = LocalDateTime.now().minusDays(30); // Default to last 30 days
            }
            if (end == null) {
                end = LocalDateTime.now();
            }
            
            // Get bookings in the date range
            var bookings = bookingService.getBookingsByScheduledTimeRange(start, end);
            
            double totalRevenue = bookings.stream()
                    .filter(b -> "PAID".equals(b.getPaymentStatus()))
                    .mapToDouble(Booking::getTotalPrice)
                    .sum();
            
            long totalBookings = bookings.size();
            long completedBookings = (long) bookings.stream()
                    .filter(b -> "COMPLETED".equals(b.getStatus()))
                    .count();
            
            revenueData.put("totalRevenue", totalRevenue);
            revenueData.put("totalBookings", totalBookings);
            revenueData.put("completedBookings", completedBookings);
            revenueData.put("averageBookingValue", totalBookings > 0 ? totalRevenue / totalBookings : 0);
            revenueData.put("startDate", start);
            revenueData.put("endDate", end);
            
            return ResponseEntity.ok(revenueData);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/vehicle-utilization")
    public ResponseEntity<Map<String, Object>> getVehicleUtilization() {
        try {
            Map<String, Object> utilizationData = new HashMap<>();
            
            // Get all vehicles
            var allVehicles = vehicleService.getAllVehicles();
            long totalVehicles = allVehicles.size();
            
            // Get vehicles by status
            long availableVehicles = vehicleService.getVehiclesByStatus("AVAILABLE").size();
            long inTransitVehicles = vehicleService.getVehiclesByStatus("IN_TRANSIT").size();
            long maintenanceVehicles = vehicleService.getVehiclesByStatus("MAINTENANCE").size();
            long outOfServiceVehicles = vehicleService.getVehiclesByStatus("OUT_OF_SERVICE").size();
            
            // Calculate utilization rates
            double utilizationRate = totalVehicles > 0 ? 
                ((double) (inTransitVehicles) / totalVehicles) * 100 : 0;
            double availabilityRate = totalVehicles > 0 ? 
                ((double) availableVehicles / totalVehicles) * 100 : 0;
            
            utilizationData.put("totalVehicles", totalVehicles);
            utilizationData.put("availableVehicles", availableVehicles);
            utilizationData.put("inTransitVehicles", inTransitVehicles);
            utilizationData.put("maintenanceVehicles", maintenanceVehicles);
            utilizationData.put("outOfServiceVehicles", outOfServiceVehicles);
            utilizationData.put("utilizationRate", utilizationRate);
            utilizationData.put("availabilityRate", availabilityRate);
            
            return ResponseEntity.ok(utilizationData);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/trips-summary")
    public ResponseEntity<Map<String, Object>> getTripsSummary(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        try {
            Map<String, Object> tripsSummary = new HashMap<>();
            
            if (start == null) {
                start = LocalDateTime.now().minusDays(7); // Default to last 7 days
            }
            if (end == null) {
                end = LocalDateTime.now();
            }
            
            // Get trips in the date range
            var trips = tripService.getTripsByScheduledTimeRange(start, end);
            
            long totalTrips = trips.size();
            long completedTrips = (long) trips.stream()
                    .filter(t -> "COMPLETED".equals(t.getStatus()))
                    .count();
            long inProgressTrips = (long) trips.stream()
                    .filter(t -> "IN_PROGRESS".equals(t.getStatus()))
                    .count();
            long scheduledTrips = (long) trips.stream()
                    .filter(t -> "SCHEDULED".equals(t.getStatus()))
                    .count();
            
            double totalDistance = trips.stream()
                    .mapToDouble(Trip::getActualDistance)
                    .sum();
            
            double averageDistance = totalTrips > 0 ? totalDistance / totalTrips : 0;
            
            tripsSummary.put("totalTrips", totalTrips);
            tripsSummary.put("completedTrips", completedTrips);
            tripsSummary.put("inProgressTrips", inProgressTrips);
            tripsSummary.put("scheduledTrips", scheduledTrips);
            tripsSummary.put("totalDistance", totalDistance);
            tripsSummary.put("averageDistance", averageDistance);
            tripsSummary.put("startDate", start);
            tripsSummary.put("endDate", end);
            
            return ResponseEntity.ok(tripsSummary);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}