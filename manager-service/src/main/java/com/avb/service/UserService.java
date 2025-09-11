package com.avb.service;

import com.avb.model.Company;
import com.avb.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

@Service
public class UserService{
    private final String URL_USERS = "http://users/api";
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private CompanyService companyService;

    public User addUser(User user) {
        Company company = companyService.getCompanyById(user.getCompanyId());
        user = restTemplate.postForObject(
                URL_USERS,
                user,
                User.class
        );

        addUserToCompany(company, user);
        return user;
    }

    public User[] getAllUsers() {
        logger.info("getAllUsers");
        return restTemplate.getForObject(
                URL_USERS,
                User[].class
        );
    }

    public User getUserById(Integer id) {
        return restTemplate.getForObject(
                URL_USERS + "/" + id,
                User.class
        );
    }

    public User deleteUserById(Integer id) {
        User user = getUserById(id);
        restTemplate.delete(URL_USERS + "/" + id);
        deleteUserFromCompany(user);
        return user;
    }

    private void deleteUserFromCompany(User user) {
        Company company = companyService.getCompanyById(user.getCompanyId());
        Integer[] usersId = company.getUsersId();
        company.setUsersId(
                Arrays.stream(usersId)
                        .filter(userId -> !userId.equals((user.getId())))
                        .toArray(Integer[]::new)
        );
        companyService.editCompany(company);
    }

    private void addUserToCompany(User user) {
        Integer companyId = user.getCompanyId();
        Company company = companyService.getCompanyById(companyId);

        addUserToCompany(company, user);
    }

    private void addUserToCompany(Company company, User user) {
        for (Integer id : company.getUsersId()) {
            if (id == user.getId()) {
                return;
            }
        }

        Integer[] usersIdOld = company.getUsersId();
        Integer[] usersId = new Integer[usersIdOld.length + 1];
        for (int i = 0; i < usersId.length - 1; i++) {
            usersId[i] = usersIdOld[i];
        }
        usersId[usersIdOld.length] = user.getId();

        company.setUsersId(usersId);
        companyService.editCompany(company);
    }

    public User editUser(User user) {
        logger.info("Service editUser user: {}", user);
        User userOld = getUserById(user.getId());

        if (!user.getCompanyId().equals(userOld.getCompanyId())) {
            deleteUserFromCompany(userOld);
            addUserToCompany(user);
        }

        ResponseEntity<User> response = restTemplate.exchange(
                URL_USERS,
                HttpMethod.PUT,
                new HttpEntity<>(user),
                User.class
        );
        return response.getBody();
    }
}
