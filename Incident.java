package com.alexronce.incidentapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

@Entity
@Table(name = "incidents")
public class Incident {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@NotBlank(message = "title is required")
private String title;

@NotBlank(message = "description is required")
@Column(length = 2000)
private String description;

@NotNull(message = "severity is required")
@Enumerated(EnumType.STRING)
private Severity severity;

private Instant createdAt = Instant.now();

public Incident() {}

public Incident(String title, String description, Severity severity) {
this.title = title;
this.description = description;
this.severity = severity;
this.createdAt = Instant.now();
}

public Long getId() { return id; }
public String getTitle() { return title; }
public String getDescription() { return description; }
public Severity getSeverity() { return severity; }
public Instant getCreatedAt() { return createdAt; }

public void setId(Long id) { this.id = id; }
public void setTitle(String title) { this.title = title; }
public void setDescription(String description) { this.description = description; }
public void setSeverity(Severity severity) { this.severity = severity; }
public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}