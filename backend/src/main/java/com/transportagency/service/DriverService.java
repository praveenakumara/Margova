package com.transportagency.service;

import com.transportagency.model.Driver;
import com.transportagency.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Optional<Driver> getDriverById(String id) {
        return driverRepository.findById(id);
    }

    public Optional<Driver> getDriverByLicenseNumber(String licenseNumber) {
        return driverRepository.findByLicenseNumber(licenseNumber);
    }

    public Driver createDriver(Driver driver) {
        driver.setCreatedAt(LocalDateTime.now());
        driver.setUpdatedAt(LocalDateTime.now());
        return driverRepository.save(driver);
    }

    public Optional<Driver> updateDriver(String id, Driver driverDetails) {
        return driverRepository.findById(id).map(driver -> {
            driver.setName(driverDetails.getName());
            driver.setEmail(driverDetails.getEmail());
            driver.setPhone(driverDetails.getPhone());
            driver.setLicenseNumber(driverDetails.getLicenseNumber());
            driver.setLicenseType(driverDetails.getLicenseType());
            driver.setStatus(driverDetails.getStatus());
            driver.setAssignedVehicleId(driverDetails.getAssignedVehicleId());
            driver.setAddress(driverDetails.getAddress());
            driver.setHireDate(driverDetails.getHireDate());
            driver.setDateOfBirth(driverDetails.getDateOfBirth());
            driver.setRating(driverDetails.getRating());
            driver.setTotalTrips(driverDetails.getTotalTrips());
            driver.setTotalEarnings(driverDetails.getTotalEarnings());
            driver.setEmergencyContact(driverDetails.getEmergencyContact());
            driver.setEmergencyPhone(driverDetails.getEmergencyPhone());
            driver.setNotes(driverDetails.getNotes());
            driver.setUpdatedAt(LocalDateTime.now());
            return driverRepository.save(driver);
        });
    }

    public boolean deleteDriver(String id) {
        return driverRepository.findById(id).map(driver -> {
            driverRepository.delete(driver);
            return true;
        }).orElse(false);
    }

    public List<Driver> getDriversByStatus(String status) {
        return driverRepository.findByStatus(status);
    }

    public List<Driver> getAvailableDrivers() {
        return driverRepository.findByStatus("AVAILABLE");
    }

    public Optional<Driver> assignVehicle(String driverId, String vehicleId) {
        return driverRepository.findById(driverId).map(driver -> {
            driver.setAssignedVehicleId(vehicleId);
            driver.setStatus("ON_TRIP");
            driver.setUpdatedAt(LocalDateTime.now());
            return driverRepository.save(driver);
        });
    }

    public Optional<Driver> unassignVehicle(String driverId) {
        return driverRepository.findById(driverId).map(driver -> {
            driver.setAssignedVehicleId(null);
            driver.setStatus("AVAILABLE");
            driver.setUpdatedAt(LocalDateTime.now());
            return driverRepository.save(driver);
        });
    }

    public Optional<Driver> updateDriverStatus(String id, String status) {
        return driverRepository.findById(id).map(driver -> {
            driver.setStatus(status);
            driver.setUpdatedAt(LocalDateTime.now());
            return driverRepository.save(driver);
        });
    }

    public List<Driver> getTopRatedDrivers(double minRating) {
        return driverRepository.findByRatingGreaterThanEqual(minRating);
    }
}
