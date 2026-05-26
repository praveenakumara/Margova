package com.transportagency.service;

import com.transportagency.model.Trip;
import com.transportagency.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TripService {
    
    @Autowired
    private TripRepository tripRepository;

    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }

    public Optional<Trip> getTripById(String id) {
        return tripRepository.findById(id);
    }

    public Optional<Trip> getTripByTripNumber(String tripNumber) {
        return tripRepository.findByTripNumber(tripNumber);
    }

    public Trip createTrip(Trip trip) {
        trip.setCreatedAt(LocalDateTime.now());
        trip.setUpdatedAt(LocalDateTime.now());
        return tripRepository.save(trip);
    }

    public Optional<Trip> updateTrip(String id, Trip tripDetails) {
        return tripRepository.findById(id).map(trip -> {
            trip.setRouteId(tripDetails.getRouteId());
            trip.setVehicleId(tripDetails.getVehicleId());
            trip.setDriverId(tripDetails.getDriverId());
            trip.setTripNumber(tripDetails.getTripNumber());
            trip.setScheduledStartTime(tripDetails.getScheduledStartTime());
            trip.setScheduledEndTime(tripDetails.getScheduledEndTime());
            trip.setStatus(tripDetails.getStatus());
            trip.setPassengerCount(tripDetails.getPassengerCount());
            trip.setActualDistance(tripDetails.getActualDistance());
            trip.setActualDuration(tripDetails.getActualDuration());
            trip.setFuelConsumed(tripDetails.getFuelConsumed());
            trip.setNotes(tripDetails.getNotes());
            trip.setUpdatedAt(LocalDateTime.now());
            return tripRepository.save(trip);
        });
    }

    public boolean deleteTrip(String id) {
        return tripRepository.findById(id).map(trip -> {
            tripRepository.delete(trip);
            return true;
        }).orElse(false);
    }

    public List<Trip> getTripsByStatus(String status) {
        return tripRepository.findByStatus(status);
    }

    public List<Trip> getTripsByVehicleId(String vehicleId) {
        return tripRepository.findByVehicleId(vehicleId);
    }

    public List<Trip> getTripsByDriverId(String driverId) {
        return tripRepository.findByDriverId(driverId);
    }

    public List<Trip> getTripsByRouteId(String routeId) {
        return tripRepository.findByRouteId(routeId);
    }

    public List<Trip> getTripsByScheduledTimeRange(LocalDateTime start, LocalDateTime end) {
        return tripRepository.findByScheduledStartTimeBetween(start, end);
    }

    public List<Trip> getTodaysTrips() {
        LocalDateTime startOfDay = LocalDateTime.now().toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        return tripRepository.findByScheduledStartTimeBetween(startOfDay, endOfDay);
    }

    public Optional<Trip> startTrip(String id) {
        return tripRepository.findById(id).map(trip -> {
            if ("SCHEDULED".equals(trip.getStatus())) {
                trip.setStatus("IN_PROGRESS");
                trip.setActualStartTime(LocalDateTime.now());
                trip.setUpdatedAt(LocalDateTime.now());
                return tripRepository.save(trip);
            }
            return trip;
        });
    }

    public Optional<Trip> completeTrip(String id, double actualDistance, double actualDuration, double fuelConsumed) {
        return tripRepository.findById(id).map(trip -> {
            if ("IN_PROGRESS".equals(trip.getStatus())) {
                trip.setStatus("COMPLETED");
                trip.setActualEndTime(LocalDateTime.now());
                trip.setActualDistance(actualDistance);
                trip.setActualDuration(actualDuration);
                trip.setFuelConsumed(fuelConsumed);
                trip.setUpdatedAt(LocalDateTime.now());
                return tripRepository.save(trip);
            }
            return trip;
        });
    }

    public List<Trip> getUpcomingTrips(int hours) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime future = now.plusHours(hours);
        return tripRepository.findByScheduledStartTimeAfter(now);
    }
}