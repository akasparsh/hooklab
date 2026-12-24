package com.hooklab;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.Instant;
import java.util.UUID;

@Entity
class Endpoint {
    @Id
    private UUID id;
    private Instant createdAt;

    protected Endpoint() {}

    Endpoint(UUID id, Instant createdAt) {
        this.id = id;
        this.createdAt = createdAt;
    }
}