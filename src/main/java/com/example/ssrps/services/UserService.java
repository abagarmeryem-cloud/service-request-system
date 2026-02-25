package com.example.ssrps.services;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ssrps.entities.ServiceRequest;
import com.example.ssrps.entities.User;
import com.example.ssrps.repository.UserRepository;
@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User createUser(User user) {
        if(user.getRequests()!=null){
            for(ServiceRequest t : user.getRequests()){
                t.setUser(user);
            }
        }
        return userRepository.save(user);
    }
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    public boolean existById(Long id) {
        return userRepository.existsById(id);
    }

    public User updateUser(Long id, User updatedUser) {
        User p=userRepository.findById(id).orElseThrow(() -> new RuntimeException("Project not found"));
        p.setName(updatedUser.getName());
        p.setEmail(updatedUser.getEmail());
        if(updatedUser.getRequests()!=null){
            p.getRequests().clear();
            for(ServiceRequest t : updatedUser.getRequests()){
                t.setUser(p);
                p.getRequests().add(t);
            }
        }
        return userRepository.save(p);
    }
    public List<User> getUsersByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
