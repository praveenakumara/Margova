package com.transportagency.repository;

import com.transportagency.model.Vehicle;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends MongoRepository<Vehicle, String> {
    Optional<Vehicle> findByLicensePlate(String licensePlate);
    List<Vehicle> findByDriverId(String driverId);
    List<Vehicle> findByStatus(String status);
    List<Vehicle> findByType(String type);
    List<Vehicle> findByStatusAndType(String status, String type);
}