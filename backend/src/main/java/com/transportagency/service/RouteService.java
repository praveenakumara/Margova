package com.transportagency.service;

import com.transportagency.model.Route;
import com.transportagency.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RouteService {
    
    @Autowired
    private RouteRepository routeRepository;

    public List<Route> getAllRoutes() {
        return routeRepository.findAll();
    }

    public Optional<Route> getRouteById(String id) {
        return routeRepository.findById(id);
    }

    public Optional<Route> getRouteByName(String name) {
        return routeRepository.findByName(name);
    }

    public Route createRoute(Route route) {
        route.setCreatedAt(LocalDateTime.now());
        route.setUpdatedAt(LocalDateTime.now());
        return routeRepository.save(route);
    }

    public Optional<Route> updateRoute(String id, Route routeDetails) {
        return routeRepository.findById(id).map(route -> {
            route.setName(routeDetails.getName());
            route.setDescription(routeDetails.getDescription());
            route.setOrigin(routeDetails.getOrigin());
            route.setDestination(routeDetails.getDestination());
            route.setWaypoints(routeDetails.getWaypoints());
            route.setDistance(routeDetails.getDistance());
            route.setEstimatedDuration(routeDetails.getEstimatedDuration());
            route.setBasePrice(routeDetails.getBasePrice());
            route.setPricePerKm(routeDetails.getPricePerKm());
            route.setStatus(routeDetails.getStatus());
            route.setVehicleIds(routeDetails.getVehicleIds());
            route.setDailyTrips(routeDetails.getDailyTrips());
            route.setUpdatedAt(LocalDateTime.now());
            return routeRepository.save(route);
        });
    }

    public boolean deleteRoute(String id) {
        return routeRepository.findById(id).map(route -> {
            routeRepository.delete(route);
            return true;
        }).orElse(false);
    }

    public List<Route> getActiveRoutes() {
        return routeRepository.findByStatus("ACTIVE");
    }

    public List<Route> getRoutesByOrigin(String origin) {
        return routeRepository.findByOrigin(origin);
    }

    public List<Route> getRoutesByDestination(String destination) {
        return routeRepository.findByDestination(destination);
    }

    public List<Route> getRoutesByDistanceRange(double minDistance, double maxDistance) {
        return routeRepository.findByDistanceBetween(minDistance, maxDistance);
    }

    public List<Route> getRoutesByDurationRange(int minDuration, int maxDuration) {
        return routeRepository.findByEstimatedDurationBetween(minDuration, maxDuration);
    }

    public double calculateRoutePrice(double distance) {
        Route route = getActiveRoutes().stream()
            .findFirst()
            .orElseThrow(() -> new RuntimeException("No active routes found"));
        return route.getBasePrice() + (route.getPricePerKm() * distance);
    }
}