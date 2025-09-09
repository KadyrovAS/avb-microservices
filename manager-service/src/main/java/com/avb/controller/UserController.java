package com.avb.controller;

import com.avb.model.User;
import com.avb.service.CompanyService;
import com.avb.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController{


    @Autowired
    private UserService service;

    @Autowired
    private DiscoveryClient discoveryClient;

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user){
        User userCreated = service.addUser(user);

        return userCreated == null ? ResponseEntity.badRequest().build(): ResponseEntity.ok(userCreated);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllCompanies(){
        User[] users = service.getAllUsers();
        return users.length == 0 ? ResponseEntity.notFound().build() : ResponseEntity.ok(Arrays.asList(users));
    }

    @GetMapping("{id}")
    public ResponseEntity<User>getUserById(@PathVariable Integer id){
            User user = service.getUserById(id);
            return user == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(user);
        }

    @DeleteMapping("{id}")
    public ResponseEntity<User> deleteUserById(@PathVariable Integer id){
        User user = service.deleteUserById(id);
        return user == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(user);
    }

    @PutMapping
    public ResponseEntity<User> editUser(@RequestBody User user){
        User userAfterEdit = service.editUser(user);
        return userAfterEdit == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(user);
    }
}
