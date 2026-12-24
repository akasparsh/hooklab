package com.hooklab;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/endpoints")
class EndpointController {
    private final EndpointRepository repository;

    EndpointController(EndpointRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    Map<String, String> create() {
        UUID id = UUID.randomUUID();
        repository.save(new Endpoint(id, Instant.now()));
        return Map.of("url", "/hooks/" + id);
    }
}