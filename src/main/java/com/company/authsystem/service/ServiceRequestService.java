package com.company.authsystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.company.authsystem.dto.ServiceRequestDTO;
import com.company.authsystem.entity.*;
import com.company.authsystem.repository.*;

@Service
public class ServiceRequestService {

    private final ServiceRequestRepository requestRepo;
    private final UserRepository userRepo;

    public ServiceRequestService(ServiceRequestRepository requestRepo, UserRepository userRepo) {
        this.requestRepo = requestRepo;
        this.userRepo = userRepo;
    }

    public ServiceRequest createRequest(Long userId, ServiceRequestDTO dto) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ServiceRequest req = new ServiceRequest();
        req.setTitle(dto.getTitle());
        req.setDescription(dto.getDescription());
        req.setStatus(RequestStatus.PENDING);
        req.setUser(user);

        return requestRepo.save(req);
    }

    public List<ServiceRequest> getUserRequests(Long userId) {
        User user = userRepo.findById(userId).orElseThrow();
        return requestRepo.findByUser(user);
    }

    public List<ServiceRequest> getAllRequests() {
        return requestRepo.findAll();
    }

    public ServiceRequest updateStatus(Long requestId, RequestStatus status) {
        ServiceRequest req = requestRepo.findById(requestId).orElseThrow();
        req.setStatus(status);
        return requestRepo.save(req);
    }
}