package com.florent.uptimechecker.api.repository;

import com.florent.uptimechecker.api.entity.Monitor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonitorRepository extends JpaRepository<Monitor, Long> {

}
