package com.avb.controller;

import com.avb.model.Company;
import com.avb.model.CompanyException;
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
    public ResponseEntity<List<Company>> getCompanies() {
        List<Company> companies = service.findAllCompanies();
        if (companies.size() == 0) {
            throw new CompanyException("404", "There are no companies in the database!");
        }
        return ResponseEntity.ok(companies);
    }

    @GetMapping("{id}")
    public ResponseEntity<Company> getCompany(@PathVariable Integer id) {
        Company company = service.findById(id);
        if (company == null) {
            throw new CompanyException("404", "There is no company with id = " + id + "  in the database!");
        }
        return ResponseEntity.ok(company);
    }

    @PostMapping
    public ResponseEntity<Company> addCompany(@RequestBody Company company) {
        service.addCompany(company);
        return ResponseEntity.ok(company);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Company> deleteCompany(@PathVariable int id) {
        Company company = service.deleteCompany(id);
        return ResponseEntity.ok(company);
    }

    @PutMapping
    public ResponseEntity<Company> editCompany(@RequestBody Company company) {
        Company com = service.editCompany(company);
        return ResponseEntity.ok(company);
    }
}
