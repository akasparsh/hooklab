package com.hooklab;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

interface EndpointRepository extends JpaRepository<Endpoint, UUID> {}