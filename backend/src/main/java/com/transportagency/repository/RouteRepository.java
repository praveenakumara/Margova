package com.transportagency.repository;

import com.transportagency.model.Route;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RouteRepository extends MongoRepository<Route, String> {
    Optional<Route> findByName(String name);
    List<Route> findByStatus(String status);
    List<Route> findByOrigin(String origin);
    List<Route> findByDestination(String destination);
    List<Route> findByDistanceBetween(double minDistance, double maxDistance);
    List<Route> findByEstimatedDurationBetween(int minDuration, int maxDuration);
}