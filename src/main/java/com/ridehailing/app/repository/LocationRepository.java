package com.ridehailing.app.repository;


import com.ridehailing.app.model.Location;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface LocationRepository extends MongoRepository<Location, String> {
    List<Location> findByUserId(String userId);
}