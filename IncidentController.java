package com.alexronce.incidentapi.controller;

import com.alexronce.incidentapi.model.Incident;
import com.alexronce.incidentapi.service.IncidentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

private final IncidentService incidentService;

public IncidentController(IncidentService incidentService) {
this.incidentService = incidentService;
}

@GetMapping
public List<Incident> getAll() {
return incidentService.getAll();
}

@PostMapping
public Incident create(@RequestBody Incident incident) {
return incidentService.create(incident);
}
}