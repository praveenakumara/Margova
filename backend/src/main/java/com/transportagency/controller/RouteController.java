package com.transportagency.controller;

import com.transportagency.model.Route;
import com.transportagency.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/routes")
@CrossOrigin(origins = "http://localhost:3000")
public class RouteController {

    @Autowired
    private RouteService routeService;

    @GetMapping
    public List<Route> getAllRoutes() {
        return routeService.getAllRoutes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Route> getRouteById(@PathVariable String id) {
        return routeService.getRouteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Route> getRouteByName(@PathVariable String name) {
        return routeService.getRouteByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Route createRoute(@RequestBody Route route) {
        return routeService.createRoute(route);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Route> updateRoute(@PathVariable String id, @RequestBody Route route) {
        return routeService.updateRoute(id, route)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoute(@PathVariable String id) {
        if (routeService.deleteRoute(id)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/active")
    public List<Route> getActiveRoutes() {
        return routeService.getActiveRoutes();
    }

    @GetMapping("/origin/{origin}")
    public List<Route> getRoutesByOrigin(@PathVariable String origin) {
        return routeService.getRoutesByOrigin(origin);
    }

    @GetMapping("/destination/{destination}")
    public List<Route> getRoutesByDestination(@PathVariable String destination) {
        return routeService.getRoutesByDestination(destination);
    }

    @GetMapping("/distance")
    public List<Route> getRoutesByDistance(@RequestParam double min, @RequestParam double max) {
        return routeService.getRoutesByDistanceRange(min, max);
    }

    @GetMapping("/duration")
    public List<Route> getRoutesByDuration(@RequestParam int min, @RequestParam int max) {
        return routeService.getRoutesByDurationRange(min, max);
    }

    @GetMapping("/price")
    public ResponseEntity<Double> calculateRoutePrice(@RequestParam double distance) {
        try {
            Double price = routeService.calculateRoutePrice(distance);
            return ResponseEntity.ok(price);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}