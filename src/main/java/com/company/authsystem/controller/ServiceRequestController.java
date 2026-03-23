package com.company.authsystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.company.authsystem.dto.ServiceRequestDTO;
import com.company.authsystem.entity.*;
import com.company.authsystem.service.ServiceRequestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/request")
public class ServiceRequestController {

    private final ServiceRequestService service;

    public ServiceRequestController(ServiceRequestService service) {
        this.service = service;
    }

    @PostMapping("/create/{userId}")
    public ServiceRequest create(@PathVariable Long userId,
    		 @Valid @RequestBody ServiceRequestDTO dto) {
        return service.createRequest(userId, dto);
    }

    @GetMapping("/user/{userId}")
    public List<ServiceRequest> userRequests(@PathVariable Long userId) {
        return service.getUserRequests(userId);
    }

    @GetMapping("/all")
    public List<ServiceRequest> allRequests() {
        return service.getAllRequests();
    }

    @PutMapping("/status/{id}")
    public ServiceRequest updateStatus(@PathVariable Long id,
                                       @RequestParam RequestStatus status) {
        return service.updateStatus(id, status);
    }
}