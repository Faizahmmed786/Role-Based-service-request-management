package com.company.authsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.authsystem.entity.ServiceRequest;
import com.company.authsystem.entity.User;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {
    List<ServiceRequest> findByUser(User user);
}