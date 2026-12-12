package com.florent.uptimechecker.api.entity;

import org.hibernate.validator.constraints.URL;

import jakarta.validation.constraints.NotBlank;

public record NewMonitor(@NotBlank @URL(regexp = "^https?://.*") String url) {}