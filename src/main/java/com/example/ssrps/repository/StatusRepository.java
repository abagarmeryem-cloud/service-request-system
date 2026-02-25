package com.example.ssrps.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ssrps.entities.Status;
public interface  StatusRepository extends JpaRepository<Status, Long> {
    Status findByName(String name);
}
