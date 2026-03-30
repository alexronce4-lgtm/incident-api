package com.alexronce.incidentapi.repository;

import com.alexronce.incidentapi.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
}