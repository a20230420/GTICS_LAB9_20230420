package org.example.cliente.repository;

import org.example.cliente.entity.Apis;
import org.example.cliente.entity.Equipos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquiposRepository extends JpaRepository<Equipos, Integer> {
}
