package com.transportagency.repository;

import com.transportagency.model.DriverAssignment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DriverAssignmentRepository extends MongoRepository<DriverAssignment, String> {
    List<DriverAssignment> findByDriverId(String driverId);
    List<DriverAssignment> findByTripId(String tripId);
    List<DriverAssignment> findByVehicleId(String vehicleId);
    List<DriverAssignment> findByStatus(String status);
    List<DriverAssignment> findByDriverIdAndStatus(String driverId, String status);
    List<DriverAssignment> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);
}
