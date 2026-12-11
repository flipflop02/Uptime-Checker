package com.florent.uptimechecker.worker.repository;

import com.florent.uptimechecker.worker.entity.RequestResult;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequestResultRepository extends JpaRepository<RequestResult, Long> {

}
