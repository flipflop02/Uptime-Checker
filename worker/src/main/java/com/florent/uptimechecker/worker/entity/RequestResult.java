package com.florent.uptimechecker.worker.entity;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "monitor_results")
public class RequestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long monitorId;        // simple colonne, sans relation JPA
    private boolean up;
    private Integer statusCode;    // null si l'appel a échoué (timeout, DNS...)
    private long responseTimeMs;
    private String error;          // null si tout s'est bien passé
    private Instant checkedAt;

    protected RequestResult() {}

    public RequestResult(Long monitorId, boolean up, Integer statusCode,
                       long responseTimeMs, String error) {
        this.monitorId = monitorId;
        this.up = up;
        this.statusCode = statusCode;
        this.responseTimeMs = responseTimeMs;
        this.error = error;
        this.checkedAt = Instant.now();
    }

    // getters
}
