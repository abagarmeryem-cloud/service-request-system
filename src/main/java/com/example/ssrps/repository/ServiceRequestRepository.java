package com.example.ssrps.repository;

import com.example.ssrps.entities.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.ssrps.entities.Categorie;
import com.example.ssrps.entities.Status;
public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {
    List<ServiceRequest> findByStatus(Status status);
    List<ServiceRequest> findByCategorie(Categorie category);
    List<ServiceRequest> findByStatusName(String statusName);
    List<ServiceRequest> findByCategorieNom(String categorieNom);
}
