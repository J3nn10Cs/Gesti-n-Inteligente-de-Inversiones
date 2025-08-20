package com.practica.PC.controller;

import com.practica.PC.model.User;
import com.practica.PC.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user){
        try{
            return ResponseEntity.status(201).body(userService.createUser(user));
        }catch (RuntimeException e){
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?>  getAllUsers(){
        return ResponseEntity.ok(userService.getUsers());
    }
}
