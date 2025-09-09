package com.avb.controller;

import com.avb.model.User;
import com.avb.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController{
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService service;

    @GetMapping
    public List<User> getAllUsers(){
        return service.findAllUsers();
    }

    @GetMapping("{id}")
    public ResponseEntity<User> getUser(@PathVariable Integer id){
        User user = service.findById(id);
        return user == null ? ResponseEntity.notFound().build(): ResponseEntity.ok(user);
    }

    @PostMapping
    public User addUser(@RequestBody User user){
        service.add(user);
        return user;
    }

    @DeleteMapping("{id}")
    public ResponseEntity<User> deleteUser(@PathVariable int id){
        User user = service.delete(id);
        return user == null ? ResponseEntity.notFound().build(): ResponseEntity.ok(user);
    }

    @DeleteMapping("/company/{id}")
    public ResponseEntity<List<User>> deleteUsersWithCompany(@PathVariable int id){
        List<User> users = service.deleteUsersWithCompany(id);
        return users.size() == 0 ? ResponseEntity.notFound().build(): ResponseEntity.ok(users);
    }

    @PutMapping
    public ResponseEntity<User> editUser(@RequestBody User user){
        User us = service.edit(user);
        return us == null ? ResponseEntity.notFound().build(): ResponseEntity.ok(user);
    }
}
