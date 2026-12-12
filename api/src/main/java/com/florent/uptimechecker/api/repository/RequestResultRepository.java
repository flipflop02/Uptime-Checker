package com.florent.uptimechecker.api.repository;

import com.florent.uptimechecker.api.entity.RequestResult;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequestResultRepository extends JpaRepository<RequestResult, Long> {

    // WHERE monitor_id = ?
    List<RequestResult> findByMonitorId(Long monitorId);

}
