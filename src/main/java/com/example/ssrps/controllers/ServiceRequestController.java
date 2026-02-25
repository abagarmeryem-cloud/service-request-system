package com.example.ssrps.controllers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ssrps.entities.ServiceRequest;
import com.example.ssrps.services.ServiceRequestService;
@RestController
@RequestMapping("/api/requests")
public class ServiceRequestController {

    private final ServiceRequestService requestService;

    public ServiceRequestController(ServiceRequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping
    public ResponseEntity<ServiceRequest> createRequest(
            @RequestBody ServiceRequest request,
            @RequestParam Long statusId,
            @RequestParam Long categorieId) {
        ServiceRequest created = requestService.createRequest(request, statusId, categorieId);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<ServiceRequest>> getAllRequests() {
        List<ServiceRequest> requests = requestService.getAllRequest();
        return ResponseEntity.ok(requests);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceRequest> getRequestById(@PathVariable Long id) {
        ServiceRequest request = requestService.getRequestById(id);
        if (request == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(request);
    }
    @GetMapping("/results")
    public String showResults() throws IOException {
        return Files.readString(Path.of("results.txt"));
    }
    @GetMapping("/status")
    public ResponseEntity<List<ServiceRequest>> getRequestsByStatus(@RequestParam String statusName) {
        List<ServiceRequest> requests = requestService.getRequestsByStatusName(statusName);
        return ResponseEntity.ok(requests);
    }

    @GetMapping("/categorie")
    public ResponseEntity<List<ServiceRequest>> getRequestsByCategorie(@RequestParam String categorieNom) {
        List<ServiceRequest> requests = requestService.getRequestsByCategorieNom(categorieNom);
        return ResponseEntity.ok(requests);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceRequest> updateRequest(
            @PathVariable Long id,
            @RequestBody ServiceRequest request) {
        ServiceRequest updated = requestService.update(id, request);
        if (updated == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequest(@PathVariable Long id) {
        requestService.delete(id);
        return ResponseEntity.noContent().build();
    }


@PostMapping("/{id}/process")
public ResponseEntity<ServiceRequest> processRequest(@PathVariable Long id) {
    ServiceRequest request = requestService.getRequestById(id);
    if (request == null) {
        return ResponseEntity.notFound().build();
    }

    ServiceRequest processed = requestService
            .processRequest(request)
            .join(); // wait for async task

    return ResponseEntity.ok(processed);
}

}

