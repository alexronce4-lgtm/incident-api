package com.alexronce.incidentapi.service;

import com.alexronce.incidentapi.model.Incident;
import com.alexronce.incidentapi.repository.IncidentRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class IncidentService {

private final IncidentRepository incidentRepository;

public IncidentService(IncidentRepository incidentRepository) {
this.incidentRepository = incidentRepository;
}

public List<Incident> getAll() {
return incidentRepository.findAll();
}

public Incident create(Incident incident) {
// ✅ Fix de l’erreur OffsetDateTime vs Instant
incident.setCreatedAt(Instant.now());
return incidentRepository.save(incident);
}
}