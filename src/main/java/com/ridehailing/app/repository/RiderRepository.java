package com.ridehailing.app.repository;

import com.ridehailing.app.model.Rider;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface RiderRepository extends MongoRepository<Rider, String> {
    Optional<Rider> findByEmail(String email);
}