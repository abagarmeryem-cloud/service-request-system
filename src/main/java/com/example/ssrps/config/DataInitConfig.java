package com.example.ssrps.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import com.example.ssrps.entities.Status;
import com.example.ssrps.repository.StatusRepository;
import com.example.ssrps.util.StatusConstants;

@Configuration
public class DataInitConfig {

    @Bean
    CommandLineRunner initStatuses(StatusRepository statusRepository) {
        return args -> {
            saveIfNotExists(statusRepository, StatusConstants.NEW);
            saveIfNotExists(statusRepository, StatusConstants.IN_PROGRESS);
            saveIfNotExists(statusRepository, StatusConstants.COMPLETED);
            saveIfNotExists(statusRepository, StatusConstants.FAILED);
        };
    }

    private void saveIfNotExists(StatusRepository repo, String name) {
        if (repo.findByName(name) == null) {
            Status status = new Status();
            status.setName(name);
            repo.save(status);
        }
    }
}
