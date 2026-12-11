package com.florent.uptimechecker.worker.consumer;

import com.florent.uptimechecker.worker.entity.CheckRequest;
import com.florent.uptimechecker.worker.entity.RequestResult;
import com.florent.uptimechecker.worker.services.WorkerService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Service

public class RabbitMQConsumer {
    
    private final RestClient restClient = RestClient.create();

    private final WorkerService service;

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQConsumer.class);

    public RabbitMQConsumer(WorkerService service) {
        this.service = service;
    }

    @RabbitListener(queues = "checks")
    public void consume(CheckRequest request){
        LOGGER.info(String.format("Id => %s url => %s", request.monitorId(), request.url()));
        long start = System.currentTimeMillis();
        try {
            var response = restClient.get().uri(request.url()).retrieve().toBodilessEntity();
            var time =  System.currentTimeMillis() - start;
            service.create(new RequestResult(request.monitorId(), true, response.getStatusCode().value(), time, null));
        } catch (RestClientResponseException e) {
            var time = System.currentTimeMillis() - start;
            service.create(new RequestResult(request.monitorId(), false, e.getStatusCode().value(), time, e.getMessage()));
        } catch (Exception e) {
            var time = System.currentTimeMillis() - start;
            service.create(new RequestResult(request.monitorId(), false, null, time, e.getMessage()));
        }
    }
    
}
