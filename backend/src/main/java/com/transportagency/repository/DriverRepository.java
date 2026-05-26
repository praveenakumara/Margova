package com.transportagency.repository;

import com.transportagency.model.Driver;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends MongoRepository<Driver, String> {
    Optional<Driver> findByLicenseNumber(String licenseNumber);
    Optional<Driver> findByEmail(String email);
    List<Driver> findByStatus(String status);
    List<Driver> findByAssignedVehicleId(String vehicleId);
    List<Driver> findByRatingGreaterThanEqual(double rating);
}
