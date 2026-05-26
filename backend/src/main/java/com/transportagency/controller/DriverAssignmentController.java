package com.transportagency.controller;

import com.transportagency.model.DriverAssignment;
import com.transportagency.service.DriverAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers/assignments")
@CrossOrigin(origins = "http://localhost:3000")
public class DriverAssignmentController {

    @Autowired
    private DriverAssignmentService assignmentService;

    @GetMapping
    public List<DriverAssignment> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DriverAssignment> getAssignmentById(@PathVariable String id) {
        return assignmentService.getAssignmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public DriverAssignment createAssignment(@RequestBody DriverAssignment assignment) {
        return assignmentService.createAssignment(assignment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DriverAssignment> updateAssignment(@PathVariable String id, @RequestBody DriverAssignment assignment) {
        return assignmentService.updateAssignment(id, assignment)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable String id) {
        if (assignmentService.deleteAssignment(id)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/driver/{driverId}")
    public List<DriverAssignment> getAssignmentsByDriver(@PathVariable String driverId) {
        return assignmentService.getAssignmentsByDriver(driverId);
    }

    @GetMapping("/trip/{tripId}")
    public List<DriverAssignment> getAssignmentsByTrip(@PathVariable String tripId) {
        return assignmentService.getAssignmentsByTrip(tripId);
    }

    @GetMapping("/status/{status}")
    public List<DriverAssignment> getAssignmentsByStatus(@PathVariable String status) {
        return assignmentService.getAssignmentsByStatus(status);
    }

    @GetMapping("/today")
    public List<DriverAssignment> getTodaysAssignments() {
        return assignmentService.getTodaysAssignments();
    }

    @PostMapping("/{id}/check-in")
    public ResponseEntity<DriverAssignment> checkIn(@PathVariable String id) {
        return assignmentService.checkIn(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/check-out")
    public ResponseEntity<DriverAssignment> checkOut(@PathVariable String id) {
        return assignmentService.checkOut(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<DriverAssignment> completeAssignment(@PathVariable String id) {
        return assignmentService.completeAssignment(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<DriverAssignment> cancelAssignment(@PathVariable String id) {
        return assignmentService.cancelAssignment(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/driver/{driverId}/active")
    public List<DriverAssignment> getActiveAssignmentsByDriver(@PathVariable String driverId) {
        return assignmentService.getActiveAssignmentsByDriver(driverId);
    }
}
