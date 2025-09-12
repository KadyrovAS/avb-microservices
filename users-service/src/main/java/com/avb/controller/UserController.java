package com.avb.controller;

import com.avb.model.User;
import com.avb.model.UserException;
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
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = service.findAllUsers();
        if (users.size() == 0) {
            throw new UserException("404", "There are no users in the database!");
        }
        return ResponseEntity.ok(users);
    }

    @GetMapping("{id}")
    public ResponseEntity<User> getUser(@PathVariable Integer id) {
        User user = service.findById(id);
        if (user == null) {
            throw new UserException("404", "There is no user with id = " + id + "  in the database!");
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping("/check")
    public void checkUsers(
            @RequestParam Integer companyId,
            @RequestBody List<Integer> usersId){
        service.checkUsers(companyId, usersId);
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        service.addUser(user);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<User> deleteUser(@PathVariable int id) {
        User user = service.deleteUser(id);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/company/{id}")
    public ResponseEntity<List<User>> deleteUsersWithCompany(@PathVariable Integer id) {
        logger.info("@DeleteMapping id: {}", id);
        List<User> users = service.deleteUsersWithCompany(id);
        return ResponseEntity.ok(users);
    }

    @PutMapping
    public ResponseEntity<User> editUser(@RequestBody User user) {
        User us = service.edit(user);
        return us == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(user);
    }
}
