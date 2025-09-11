package com.avb.controller;

import com.avb.model.Company;
import com.avb.service.CompanyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/company")
public class CompanyController{
    private static final Logger logger = LoggerFactory.getLogger(CompanyController.class);

    @Autowired
    private CompanyService service;

    @Autowired
    private DiscoveryClient discoveryClient;

    @PostMapping
    public ResponseEntity<Company> addCompany(@RequestBody Company company){
        Company createCompany = service.addCompany(company);
        return ResponseEntity.ok(createCompany);
    }

    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies(){
        Company[] companies = service.getAllCompanies();
        return ResponseEntity.ok(Arrays.asList(companies));
    }

    @GetMapping("{id}")
    public ResponseEntity<Company>getCompanyById(@PathVariable Integer id){
            Company company = service.getCompanyById(id);
            return ResponseEntity.ok(company);
        }

    @DeleteMapping("{id}")
    public ResponseEntity<Company> deleteCompanyById(@PathVariable Integer id){
        Company company = service.deleteCompanyById(id);
        return ResponseEntity.ok(company);
    }

    @PutMapping
    public ResponseEntity<Company> editCompany(@RequestBody Company company){
        Company companyAfterEdit = service.editCompany(company);
        return ResponseEntity.ok(company);
    }
}
