package com.jobquest.backend.repository;

import com.jobquest.backend.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    // JpaRepository provides basic CRUD operations
    // You can add custom query methods here if needed
}