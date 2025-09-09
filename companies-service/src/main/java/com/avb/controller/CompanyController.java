package com.avb.controller;

import com.avb.model.Company;
import com.avb.service.CompanyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CompanyController{
    private static final Logger logger = LoggerFactory.getLogger(CompanyController.class);
    @Autowired
    private CompanyService service;

    @GetMapping
    public List<Company> getCompanies(){
        return service.findAllCompanies();
    }

    @GetMapping("{id}")
    public ResponseEntity<Company> getCompany(@PathVariable Integer id){
        Company company = service.findById(id);
        return company == null ? ResponseEntity.notFound().build(): ResponseEntity.ok(company);
    }

    @PostMapping
    public Company addCompany(@RequestBody Company company){
        service.add(company);
        return company;
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Company> deleteCompany(@PathVariable int id){
        Company company = service.delete(id);
        return company == null ? ResponseEntity.notFound().build(): ResponseEntity.ok(company);
    }

    @PutMapping
    public ResponseEntity<Company> editCompany(@RequestBody Company company){
        Company com = service.edit(company);
        return com == null ? ResponseEntity.notFound().build(): ResponseEntity.ok(company);
    }
}
