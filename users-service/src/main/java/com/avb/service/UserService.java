package com.avb.service;

import com.avb.model.UserException;
import com.avb.model.User;
import com.avb.repository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService{
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepo repository;

    public List<User> findAllUsers() {
        return repository.findAll();
    }

    public User findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public User addUser(User user) {
        if (user.getId() != null) {
            User userInDataBase = findById(user.getId());
            if (userInDataBase != null) {
                throw new UserException("403",
                        "The operation was rejected! The user with id = " +
                                user.getId() +
                                " is already registered in the database!");
            }
        }
        return repository.save(user);
    }

    public User deleteUser(Integer id) {
        Optional<User> userOptional = repository.findById(id);
        if (userOptional.isPresent()) {
            repository.deleteById(id);
            return userOptional.get();
        }
        throw new UserException("404", "There is no user with id = " + id + "  in the database!");
    }

    public List<User> deleteUsersWithCompany(Integer id) {
        List<User> users = repository.findByCompanyId(id);

        for (User user : users) {
            deleteUser(user.getId());
        }
        return users;
    }

    public User edit(User user) {
        if (user.getId() == null || !repository.existsById(user.getId())) {
            throw new UserException("404", "There is no user with id = " + user.getId() + " in the database!");
        }
        return repository.save(user);
    }

    public void checkUsers(Integer companyId, List<Integer> usersId) {
        for (Integer id : usersId) {
            User user = findById(id);
            if (user == null) {
                throw new UserException("404", "There is no user with id = " + id + " in the database!");
            } else if (user != null && user.getCompanyId() != companyId) {
                throw new UserException("403", "The user with id = " +
                        id +
                        " works for another organization.");
            }
        }
    }
}
