package com.avb.service;

import com.avb.model.Company;
import com.avb.model.CompanyException;
import com.avb.repository.CompanyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService{
    @Autowired
    private CompanyRepo repository;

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
        return repository.save(company);
    }
}
