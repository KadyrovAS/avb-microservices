package com.avb.service;

import com.avb.model.Company;
import com.avb.repository.CompanyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService{
    @Autowired
    private CompanyRepo repository;

    public List<Company> findAllCompanies(){
        return repository.findAll();
    }

    public Company findById(Integer id){
        return repository.findById(id).orElse(null);
    }

    public Company add(Company company){
        return repository.save(company);
    }

    public Company delete(Integer id){
        Optional<Company> userOptional = repository.findById(id);
        if (userOptional.isPresent()) {
            repository.deleteById(id);
            return userOptional.get();
        }
        return null;
    }

    public Company edit(Company company){
        if (company.getId() != null && repository.existsById(company.getId())) {
            return repository.save(company);
        }
        return null;
    }
}
