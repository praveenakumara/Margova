package com.transportagency.service;

import com.transportagency.model.DriverAssignment;
import com.transportagency.repository.DriverAssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DriverAssignmentService {

    @Autowired
    private DriverAssignmentRepository assignmentRepository;

    public List<DriverAssignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    public Optional<DriverAssignment> getAssignmentById(String id) {
        return assignmentRepository.findById(id);
    }

    public DriverAssignment createAssignment(DriverAssignment assignment) {
        assignment.setCreatedAt(LocalDateTime.now());
        assignment.setUpdatedAt(LocalDateTime.now());
        return assignmentRepository.save(assignment);
    }

    public Optional<DriverAssignment> updateAssignment(String id, DriverAssignment details) {
        return assignmentRepository.findById(id).map(a -> {
            a.setDriverId(details.getDriverId());
            a.setTripId(details.getTripId());
            a.setVehicleId(details.getVehicleId());
            a.setRouteId(details.getRouteId());
            a.setStartTime(details.getStartTime());
            a.setEndTime(details.getEndTime());
            a.setStatus(details.getStatus());
            a.setNotes(details.getNotes());
            a.setUpdatedAt(LocalDateTime.now());
            return assignmentRepository.save(a);
        });
    }

    public boolean deleteAssignment(String id) {
        return assignmentRepository.findById(id).map(a -> {
            assignmentRepository.delete(a);
            return true;
        }).orElse(false);
    }

    public List<DriverAssignment> getAssignmentsByDriver(String driverId) {
        return assignmentRepository.findByDriverId(driverId);
    }

    public List<DriverAssignment> getAssignmentsByTrip(String tripId) {
        return assignmentRepository.findByTripId(tripId);
    }

    public List<DriverAssignment> getAssignmentsByStatus(String status) {
        return assignmentRepository.findByStatus(status);
    }

    public List<DriverAssignment> getTodaysAssignments() {
        LocalDateTime startOfDay = LocalDateTime.now().toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        return assignmentRepository.findByStartTimeBetween(startOfDay, endOfDay);
    }

    public Optional<DriverAssignment> checkIn(String id) {
        return assignmentRepository.findById(id).map(a -> {
            a.setStatus("CHECKED_IN");
            a.setUpdatedAt(LocalDateTime.now());
            return assignmentRepository.save(a);
        });
    }

    public Optional<DriverAssignment> checkOut(String id) {
        return assignmentRepository.findById(id).map(a -> {
            a.setStatus("CHECKED_OUT");
            a.setUpdatedAt(LocalDateTime.now());
            return assignmentRepository.save(a);
        });
    }

    public Optional<DriverAssignment> completeAssignment(String id) {
        return assignmentRepository.findById(id).map(a -> {
            a.setStatus("COMPLETED");
            a.setUpdatedAt(LocalDateTime.now());
            return assignmentRepository.save(a);
        });
    }

    public Optional<DriverAssignment> cancelAssignment(String id) {
        return assignmentRepository.findById(id).map(a -> {
            a.setStatus("CANCELLED");
            a.setUpdatedAt(LocalDateTime.now());
            return assignmentRepository.save(a);
        });
    }

    public List<DriverAssignment> getActiveAssignmentsByDriver(String driverId) {
        return assignmentRepository.findByDriverIdAndStatus(driverId, "CHECKED_IN");
    }
}
