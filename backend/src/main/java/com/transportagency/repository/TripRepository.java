package com.transportagency.repository;

import com.transportagency.model.Trip;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TripRepository extends MongoRepository<Trip, String> {
    Optional<Trip> findByTripNumber(String tripNumber);
    List<Trip> findByVehicleId(String vehicleId);
    List<Trip> findByDriverId(String driverId);
    List<Trip> findByRouteId(String routeId);
    List<Trip> findByStatus(String status);
    List<Trip> findByScheduledStartTimeBetween(LocalDateTime start, LocalDateTime end);
    List<Trip> findByScheduledStartTimeAfter(LocalDateTime dateTime);
    List<Trip> findByActualStartTimeBetween(LocalDateTime start, LocalDateTime end);
    
    @Query("{'status': ?0, 'scheduledStartTime': {$gte: ?1, $lte: ?2}}")
    List<Trip> findByStatusAndScheduledTimeRange(String status, LocalDateTime start, LocalDateTime end);
}