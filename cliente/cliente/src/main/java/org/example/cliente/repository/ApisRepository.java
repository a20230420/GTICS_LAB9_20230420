package org.example.cliente.repository;

import org.example.cliente.entity.Apis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApisRepository extends JpaRepository<Apis, Integer> {
}
