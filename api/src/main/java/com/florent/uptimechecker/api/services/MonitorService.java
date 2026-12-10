package com.florent.uptimechecker.api.services;

import java.util.List;
import java.util.Optional;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.florent.uptimechecker.api.dto.CheckRequest;
import com.florent.uptimechecker.api.config.RabbitMQConfig;
import com.florent.uptimechecker.api.entity.Monitor;
import com.florent.uptimechecker.api.entity.NewMonitor;
import com.florent.uptimechecker.api.repository.MonitorRepository;

@Service

public class MonitorService {

    private final MonitorRepository repository;
    private final RabbitTemplate rabbitTemplate;

    public MonitorService(MonitorRepository repository, RabbitTemplate rabbitTemplate) {
        this.repository = repository;
        this.rabbitTemplate = rabbitTemplate;
    }

    public Monitor create(NewMonitor request) {
        Monitor monitor = repository.save(new Monitor(request.url()));

        rabbitTemplate.convertAndSend(
            RabbitMQConfig.CHECKS_QUEUE,
            new CheckRequest(monitor.getId(), monitor.getUrl()));
        return monitor;
    }

    public Optional<Monitor> find(Long id) {
        return repository.findById(id);
    }

    public List<Monitor> findAll() {
        return repository.findAll();
    }
}