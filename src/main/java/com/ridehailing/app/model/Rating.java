package com.ridehailing.app.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "ratings")
public class Rating {

    @Id
    private String id;

    private String rideId;
    private String givenByUserId;
    private String receivedByUserId;
    private Integer score;
    private String comment;
}