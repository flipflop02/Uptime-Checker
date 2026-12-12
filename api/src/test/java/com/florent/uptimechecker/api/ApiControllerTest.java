package com.florent.uptimechecker.api;

// JUnit 5
import org.junit.jupiter.api.Test;

// Spring Boot 4 : @WebMvcTest a changé de package
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;

// Injection et mocks
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

// MockMvc
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.florent.uptimechecker.api.services.MonitorService;
import com.florent.uptimechecker.api.services.RequestResultService;
import com.florent.uptimechecker.api.controllers.MonitorController;

import com.florent.uptimechecker.api.entity.Monitor;

// Imports statiques (méthodes utilisées sans préfixe)
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import java.util.Optional;


@WebMvcTest(MonitorController.class)
class MonitorControllerTest {

    @Autowired MockMvc mvc;
    @MockitoBean MonitorService service;
    @MockitoBean RequestResultService requestResultService;

    @Test
    void postValidUrl_returns202() throws Exception {
        when(service.create(any())).thenReturn(new Monitor("https://example.com"));

        mvc.perform(post("/monitors")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"url": "https://example.com"}
                    """))
            .andExpect(status().isAccepted())
            .andExpect(jsonPath("$.url").value("https://example.com"));
    }

    @Test
    void postInvalidUrl_returns400() throws Exception {
        mvc.perform(post("/monitors")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"url": "pas-une-url"}
                    """))
           .andExpect(status().isBadRequest());
    }

    @Test
    void getUnknownMonitor_returns404() throws Exception {
        when(service.find(99L)).thenReturn(Optional.empty());

        mvc.perform(get("/monitors/99"))
           .andExpect(status().isNotFound());
    }
}