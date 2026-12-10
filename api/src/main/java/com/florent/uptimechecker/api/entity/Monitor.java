package com.florent.uptimechecker.api.entity;

import jakarta.persistence.*;

@Entity
public class Monitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String url;

    protected Monitor() {}

    public Monitor(String url) {
        this.url = url;
    }

    public Long getId() { return id; }
    public String getUrl() { return url; }
}