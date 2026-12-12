package com.florent.uptimechecker.api.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.florent.uptimechecker.api.entity.RequestResult;
import com.florent.uptimechecker.api.repository.RequestResultRepository;

@Service

public class RequestResultService {

    private final RequestResultRepository repository;

    public RequestResultService(RequestResultRepository repository) {
        this.repository = repository;
    }

    public Optional<RequestResult> find(Long id) {
        return repository.findById(id);
    }

    public List<RequestResult> findForMonitorId(Long monitorId) {
        return repository.findByMonitorId(monitorId);
    }

    public List<RequestResult> findAll() {
        return repository.findAll();
    }
}