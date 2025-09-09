package com.avb.controller;

import com.avb.model.Company;
import com.avb.service.CompanyService;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/company")
public class CompanyController{


    @Autowired
    private CompanyService service;

    @Autowired
    private DiscoveryClient discoveryClient;

    @PostMapping
    public ResponseEntity<Company> addCompany(@RequestBody Company company){
        Company createCompany = service.addCompany(company);

        return createCompany == null ? ResponseEntity.badRequest().build(): ResponseEntity.ok(createCompany);
    }

    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies(){
        Company[] companies = service.getAllCompanies();
        return companies.length == 0 ? ResponseEntity.notFound().build() : ResponseEntity.ok(Arrays.asList(companies));
    }

    @GetMapping("{id}")
    public ResponseEntity<Company>getCompanyById(@PathVariable Integer id){
            Company company = service.getCompanyById(id);
            return company == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(company);
        }

    @DeleteMapping("{id}")
    public ResponseEntity<Company> deleteCompanyById(@PathVariable Integer id){
        Company company = service.deleteCompanyById(id);
        return company == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(company);
    }

    @PutMapping
    public ResponseEntity<Company> editCompany(@RequestBody Company company){
        Company companyAfterEdit = service.editCompany(company);
        return company == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(company);
    }
}
