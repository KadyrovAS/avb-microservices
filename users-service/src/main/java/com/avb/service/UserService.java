package com.avb.service;

import com.avb.model.User;
import com.avb.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService{
    @Autowired
    private UserRepo repository;

    public List<User> findAllUsers(){
        return repository.findAll();
    }

    public User findById(Integer id){
        return repository.findById(id).orElse(null);
    }

    public User add(User user){
        return repository.save(user);
    }

    public User delete(Integer id){
        Optional<User> userOptional = repository.findById(id);
        if (userOptional.isPresent()) {
            repository.deleteById(id);
            return userOptional.get();
        }
        return null;
    }

    public List<User> deleteUsersWithCompany(int id){
        List<User> users = new LinkedList<>();
        for (User user: findAllUsers()){
            if (user.getCompanyId() == id){
                users.add(user);
                delete(user.getId());
            }
        }
        return users;
    }

    public User edit(User user){
        if (user.getId() != null && repository.existsById(user.getId())) {
            return repository.save(user);
        }
        return null;
    }
}
