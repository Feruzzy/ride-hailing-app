package com.ridehailing.app.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "locations")
public class Location {

    @Id
    private String id;

    private String userId;
    private String name;
    private String address;
    private double latitude;
    private double longitude;
}