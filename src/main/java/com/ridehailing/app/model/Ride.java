package com.ridehailing.app.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "rides")
public class Ride {

    @Id
    private String id;

    private Rider rider;
    private Driver driver;

    private String pickupAddress;
    private String dropoffAddress;
    private Double fare;
    private String status;
}