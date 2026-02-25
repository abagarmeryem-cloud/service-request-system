package com.example.ssrps.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.example.ssrps.entities.Categorie;
import com.example.ssrps.entities.ProcessingLog;
import com.example.ssrps.entities.ServiceRequest;
import com.example.ssrps.entities.Status;
import com.example.ssrps.repository.CategorieRepository;
import com.example.ssrps.repository.ProcessingLogRepository;
import com.example.ssrps.repository.ServiceRequestRepository;
import com.example.ssrps.repository.StatusRepository;
import com.example.ssrps.util.DateUtil;
import com.example.ssrps.util.FileLogUtil;
import com.example.ssrps.util.StatusConstants;
import com.example.ssrps.util.ThreadUtil;
@Service
public class ServiceRequestService {
    private final ServiceRequestRepository requestRepository;
    private final StatusRepository statusRepository;
    private final CategorieRepository categorieRepository;
    private final ProcessingLogRepository logRepository;
  
    public ServiceRequestService(CategorieRepository categorieRepository, ProcessingLogRepository logRepository, ServiceRequestRepository requestRepository, StatusRepository statusRepository) {
        this.categorieRepository = categorieRepository;
        this.logRepository = logRepository;
        this.requestRepository = requestRepository;
        this.statusRepository = statusRepository;
    }
    public ServiceRequest createRequest(ServiceRequest request, Long statusId, Long categorieId) {
        request.setStatus(statusRepository.findById(statusId).orElse(null));
        request.setCategorie(categorieRepository.findById(categorieId).orElse(null));
        request.setCreatedAt(DateUtil.now());
        return requestRepository.save(request);
    }
    public List<ServiceRequest> getAllRequest(){
        return requestRepository.findAll();
    }
    public ServiceRequest getRequestById(Long id){
        return requestRepository.findById(id).orElse(null);
    }
    public List<ServiceRequest> getRequestsByStatus(Status status) {
        return requestRepository.findByStatus(status);
    }
    public List<ServiceRequest> getRequestsByCategorie(Categorie category) {
        return requestRepository.findByCategorie(category);
    }
    public List<ServiceRequest> getRequestsByStatusName(String statusName) {
        return requestRepository.findByStatusName(statusName);
    }
    public List<ServiceRequest> getRequestsByCategorieNom(String categorieNom) {
        return requestRepository.findByCategorieNom(categorieNom);
    }
    public ServiceRequest update(Long id,ServiceRequest request) {
        ServiceRequest t=requestRepository.findById(id).orElse(null);
        t.setStatus(request.getStatus());
        t.setTitle(request.getTitle());
        t.setDescription(request.getDescription());
        t.setCreatedAt(request.getCreatedAt());
        return requestRepository.save(t);
    }
    public void delete(Long id) {
        requestRepository.deleteById(id);
    }
    @Async
    public CompletableFuture<ServiceRequest> processRequest(ServiceRequest request){
        Status inProgress = statusRepository.findByName(StatusConstants.IN_PROGRESS);
        Status completed  = statusRepository.findByName(StatusConstants.COMPLETED);
        Status failed     = statusRepository.findByName(StatusConstants.FAILED);
        try{
        request.setStatus(inProgress);
        requestRepository.save(request);
        ProcessingLog log = new ProcessingLog();
        log.setServiceRequest(request);
        log.setMessage("Processing started");
        log.setTimestamp(LocalDateTime.now());
        log.setThreadName(Thread.currentThread().getName());
        logRepository.save(log);   
        ThreadUtil.sleep(2000);
        request.setStatus(completed); // assuming 3 = COMPLETED
        requestRepository.save(request);
        ProcessingLog completedLog = new ProcessingLog();
        completedLog.setServiceRequest(request);
        completedLog.setMessage("Processing completed");
        completedLog.setTimestamp(LocalDateTime.now());
        completedLog.setThreadName(Thread.currentThread().getName());
        logRepository.save(completedLog);    
        }catch(Exception e){
        request.setStatus(failed); // assuming 4 = FAILED
        requestRepository.save(request);
        ProcessingLog failedLog = new ProcessingLog();
        failedLog.setServiceRequest(request);
        failedLog.setMessage("Processing failed: " + e.getMessage());
        failedLog.setTimestamp(LocalDateTime.now());
        failedLog.setThreadName(Thread.currentThread().getName());
        logRepository.save(failedLog);
        }
        return CompletableFuture.completedFuture(request);
    }

    private void saveLog(ServiceRequest request, String message){
        ProcessingLog log=new ProcessingLog();
        log.setServiceRequest(request);
        log.setMessage(message);
        log.setTimestamp(LocalDateTime.now());
        log.setThreadName(Thread.currentThread().getName());

        //FICHIER EXTERNE

        FileLogUtil.write(
            "Request "+ request.getId()+
            " | "+message+
            " Thread = "+Thread.currentThread().getName()
        );
    }

}