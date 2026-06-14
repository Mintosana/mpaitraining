package org.example.exam2.repository;

import org.example.exam2.model.Comanda;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComandaRepository extends JpaRepository<Comanda,Long> {
    List<Comanda> findByStatus(String status);
}
