package com.example.ssrps.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ssrps.entities.User;
import com.example.ssrps.services.UserService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("API/users")
public class UserController {
    @Autowired
    private UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }
    //ALL USERS
    @GetMapping
    public ResponseEntity<List<User>> getUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    //RECUPERER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user= userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build(); // 404
        }
        return ResponseEntity.ok(user); // 200
    }

    //RECUPERER BY EMAIL
    @GetMapping("/email")
    public ResponseEntity<List<User>> getByEmail(@PathVariable String email){
        List<User> users=userService.getUsersByEmail(email);
        if(users==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(users);
    }

    //CREATION user
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User saveUser=userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveUser);
    }

    //MODIFIER
    @PutMapping("/{id}")
    public ResponseEntity<User> UbdateUser(@PathVariable Long id, @RequestBody User userNew) {
        User updateuser=userService.updateUser(id, userNew);
        if(updateuser==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updateuser);
    }
    //DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        boolean exist=userService.existById(id);
        if(!exist){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
            userService.deleteUser(id);
            return ResponseEntity.ok("User deleted successfully");
    }
}

