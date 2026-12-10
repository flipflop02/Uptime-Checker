package com.florent.uptimechecker.api.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.florent.uptimechecker.api.services.MonitorService;
import com.florent.uptimechecker.api.entity.Monitor;
import com.florent.uptimechecker.api.entity.NewMonitor;

@RestController
@RequestMapping("/monitors")
public class MonitorController {

    private final MonitorService service;

    public MonitorController(MonitorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Monitor> getMonitors() {
        return service.findAll();
    }
    @PostMapping
    public ResponseEntity<Monitor> createMonitor(@RequestBody NewMonitor body) {
        return ResponseEntity.accepted().body(service.create(body));
    }
}