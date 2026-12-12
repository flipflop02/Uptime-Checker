package com.florent.uptimechecker.api.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.florent.uptimechecker.api.services.MonitorService;
import com.florent.uptimechecker.api.services.RequestResultService;

import jakarta.validation.Valid;

import com.florent.uptimechecker.api.entity.Monitor;
import com.florent.uptimechecker.api.entity.NewMonitor;
import com.florent.uptimechecker.api.entity.RequestResult;

@RestController
@RequestMapping("/monitors")
public class MonitorController {

    private final MonitorService service;
    private final RequestResultService requestResultService;

    public MonitorController(MonitorService service, RequestResultService requestResultService) {
        this.service = service;
        this.requestResultService = requestResultService;
    }

    @GetMapping("/results/{monitorId}")
    public List<RequestResult> getResultsForMonitorId(@PathVariable Long monitorId) {
        return requestResultService.findForMonitorId(monitorId);
    }

    @GetMapping("/results")
    public List<RequestResult> getResults() {
        return requestResultService.findAll();
    }

    @GetMapping
    public List<Monitor> getMonitors() {
        return service.findAll();
    }
    @PostMapping
    public ResponseEntity<Monitor> createMonitor(@Valid @RequestBody NewMonitor body) {
        return ResponseEntity.accepted().body(service.create(body));
    }
}