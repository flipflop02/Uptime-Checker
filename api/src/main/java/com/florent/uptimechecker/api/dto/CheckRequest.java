package com.florent.uptimechecker.api.dto;

public record CheckRequest(Long monitorId, String url) {}