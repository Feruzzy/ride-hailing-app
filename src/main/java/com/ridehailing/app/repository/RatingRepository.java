package com.ridehailing.app.repository;

import com.ridehailing.app.model.Rating;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RatingRepository extends MongoRepository<Rating, String> {
    List<Rating> findByReceivedByUserId(String receivedByUserId);
    List<Rating> findByRideId(String rideId);
}