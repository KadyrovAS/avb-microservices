package com.avb.service;

import com.avb.model.Company;
import com.avb.model.CompanyException;
import com.avb.repository.CompanyRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class CompanyService{
    private final String URL_USERS = "http://users/api";
    private static final Logger logger = LoggerFactory.getLogger(CompanyService.class);

    @Autowired
    private CompanyRepo repository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Company> findAllCompanies() {
        return repository.findAll();
    }

    public Company findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Company addCompany(Company company) {
        if (company.getId() != null) {
            Company companyInDataBase = findById(company.getId());
            if (companyInDataBase != null) {
                throw new CompanyException("403",
                        "The operation was rejected! The company with id = " +
                                company.getId() +
                                " is already registered in the database!");
            }
        }

        if (company.getUsersId() == null) {
            company.setUsersId(new Integer[0]);
        }

        checkUsers(company);
        return repository.save(company);
    }

    public Company deleteCompany(Integer id) {
        Optional<Company> userOptional = repository.findById(id);
        if (userOptional.isPresent()) {
            repository.deleteById(id);
            return userOptional.get();
        }
        throw new CompanyException("404", "There is no company with id = " + id + "  in the database!");
    }

    public Company editCompany(Company company) {
        if (company.getId() == null || !repository.existsById(company.getId())) {
            throw new CompanyException("404", "There is no company with id = " + company.getId() + " in the database!");
        }
        if (company.getUsersId().length != company.getUsersId().length){
            throw new CompanyException("403", "You cannot change the list of employees in this operation!");
        }
        Company companyOld = repository.findById(company.getId()).orElse(null);

        logger.info("");
        for (Integer idOld: companyOld.getUsersId()){
            boolean wasFound = false;
            for (Integer id: company.getUsersId()){
                if (id == idOld){
                    wasFound = true;
                    break;
                }
            }
            if (!wasFound) {
                throw new CompanyException("403", "You cannot change the list of employees in this operation!");
            }
        }

        return repository.save(company);
    }

    private void checkUsers(Company company) {
        restTemplate.postForObject(
                URL_USERS + "/check?companyId=" + company.getId(),
                new HttpEntity<>(Arrays.asList(company.getUsersId())),
                Integer[].class
        );
    }

}
