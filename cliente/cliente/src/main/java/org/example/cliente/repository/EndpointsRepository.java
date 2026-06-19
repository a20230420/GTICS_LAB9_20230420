package org.example.cliente.repository;

import org.example.cliente.entity.Endpoints;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EndpointsRepository extends JpaRepository<Endpoints, Integer> {
}
