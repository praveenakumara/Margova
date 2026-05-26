package com.transportagency.service;

import com.transportagency.model.Vehicle;
import com.transportagency.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VehicleService {
    
    @Autowired
    private VehicleRepository vehicleRepository;

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Optional<Vehicle> getVehicleById(String id) {
        return vehicleRepository.findById(id);
    }

    public Optional<Vehicle> getVehicleByLicensePlate(String licensePlate) {
        return vehicleRepository.findByLicensePlate(licensePlate);
    }

    public Vehicle createVehicle(Vehicle vehicle) {
        vehicle.setCreatedAt(LocalDateTime.now());
        vehicle.setUpdatedAt(LocalDateTime.now());
        return vehicleRepository.save(vehicle);
    }

    public Optional<Vehicle> updateVehicle(String id, Vehicle vehicleDetails) {
        return vehicleRepository.findById(id).map(vehicle -> {
            vehicle.setLicensePlate(vehicleDetails.getLicensePlate());
            vehicle.setMake(vehicleDetails.getMake());
            vehicle.setModel(vehicleDetails.getModel());
            vehicle.setYear(vehicleDetails.getYear());
            vehicle.setType(vehicleDetails.getType());
            vehicle.setCapacity(vehicleDetails.getCapacity());
            vehicle.setStatus(vehicleDetails.getStatus());
            vehicle.setDriverId(vehicleDetails.getDriverId());
            vehicle.setLastMaintenanceDate(vehicleDetails.getLastMaintenanceDate());
            vehicle.setNextMaintenanceDate(vehicleDetails.getNextMaintenanceDate());
            vehicle.setCurrentOdometer(vehicleDetails.getCurrentOdometer());
            vehicle.setFuelLevel(vehicleDetails.getFuelLevel());
            vehicle.setLatitude(vehicleDetails.getLatitude());
            vehicle.setLongitude(vehicleDetails.getLongitude());
            vehicle.setUpdatedAt(LocalDateTime.now());
            return vehicleRepository.save(vehicle);
        });
    }

    public boolean deleteVehicle(String id) {
        return vehicleRepository.findById(id).map(vehicle -> {
            vehicleRepository.delete(vehicle);
            return true;
        }).orElse(false);
    }

    public List<Vehicle> getVehiclesByStatus(String status) {
        return vehicleRepository.findByStatus(status);
    }

    public List<Vehicle> getVehiclesByType(String type) {
        return vehicleRepository.findByType(type);
    }

    public List<Vehicle> getVehiclesByDriverId(String driverId) {
        return vehicleRepository.findByDriverId(driverId);
    }

    public List<Vehicle> getAvailableVehicles() {
        return vehicleRepository.findByStatus("AVAILABLE");
    }

    public Optional<Vehicle> updateVehicleLocation(String id, double latitude, double longitude) {
        return vehicleRepository.findById(id).map(vehicle -> {
            vehicle.setLatitude(latitude);
            vehicle.setLongitude(longitude);
            vehicle.setUpdatedAt(LocalDateTime.now());
            return vehicleRepository.save(vehicle);
        });
    }

    public Optional<Vehicle> updateVehicleFuelLevel(String id, double fuelLevel) {
        return vehicleRepository.findById(id).map(vehicle -> {
            vehicle.setFuelLevel(fuelLevel);
            vehicle.setUpdatedAt(LocalDateTime.now());
            return vehicleRepository.save(vehicle);
        });
    }
}