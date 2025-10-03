package com.smartinventory.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "alerts")
public class Alert {
    @Id
    private String id;
    private String productId;
    private String message;
    private LocalDateTime createdAt = LocalDateTime.now();

    // getters & setters
}
