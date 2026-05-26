package com.transportagency.controller;

import com.transportagency.model.Trip;
import com.transportagency.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/scheduling/trips")
@CrossOrigin(origins = "http://localhost:3000")
public class TripController {

    @Autowired
    private TripService tripService;

    @GetMapping
    public List<Trip> getAllTrips() {
        return tripService.getAllTrips();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trip> getTripById(@PathVariable String id) {
        return tripService.getTripById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/number/{tripNumber}")
    public ResponseEntity<Trip> getTripByTripNumber(@PathVariable String tripNumber) {
        return tripService.getTripByTripNumber(tripNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Trip createTrip(@RequestBody Trip trip) {
        return tripService.createTrip(trip);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Trip> updateTrip(@PathVariable String id, @RequestBody Trip trip) {
        return tripService.updateTrip(id, trip)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrip(@PathVariable String id) {
        if (tripService.deleteTrip(id)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/status/{status}")
    public List<Trip> getTripsByStatus(@PathVariable String status) {
        return tripService.getTripsByStatus(status);
    }

    @GetMapping("/vehicle/{vehicleId}")
    public List<Trip> getTripsByVehicle(@PathVariable String vehicleId) {
        return tripService.getTripsByVehicleId(vehicleId);
    }

    @GetMapping("/driver/{driverId}")
    public List<Trip> getTripsByDriver(@PathVariable String driverId) {
        return tripService.getTripsByDriverId(driverId);
    }

    @GetMapping("/route/{routeId}")
    public List<Trip> getTripsByRoute(@PathVariable String routeId) {
        return tripService.getTripsByRouteId(routeId);
    }

    @GetMapping("/scheduled")
    public List<Trip> getTripsByScheduledTimeRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return tripService.getTripsByScheduledTimeRange(start, end);
    }

    @GetMapping("/today")
    public List<Trip> getTodaysTrips() {
        return tripService.getTodaysTrips();
    }

    @GetMapping("/upcoming")
    public List<Trip> getUpcomingTrips(@RequestParam(defaultValue = "24") int hours) {
        return tripService.getUpcomingTrips(hours);
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<Trip> startTrip(@PathVariable String id) {
        return tripService.startTrip(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<Trip> completeTrip(@PathVariable String id,
                                          @RequestParam double actualDistance,
                                          @RequestParam double actualDuration,
                                          @RequestParam double fuelConsumed) {
        return tripService.completeTrip(id, actualDistance, actualDuration, fuelConsumed)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}