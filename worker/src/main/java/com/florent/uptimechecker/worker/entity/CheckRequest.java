package com.florent.uptimechecker.worker.entity;

public record CheckRequest(Long monitorId, String url) {}