package com.florent.uptimechecker.worker.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.florent.uptimechecker.worker.entity.RequestResult;
import com.florent.uptimechecker.worker.repository.RequestResultRepository;

@Service

public class WorkerService {

    private final RequestResultRepository repository;

    public WorkerService(RequestResultRepository repository) {
        this.repository = repository;
    }

    public RequestResult create(RequestResult request) {
        RequestResult result = repository.save(request);

        return result;
    }

    public Optional<RequestResult> find(Long id) {
        return repository.findById(id);
    }

    public List<RequestResult> findAll() {
        return repository.findAll();
    }
}