package com.avb.service;

import com.avb.model.Company;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class CompanyService{
    private final String URL_Company = "http://companies/api";
    private final String URL_USERS = "http://users/api";

    @Autowired
    private RestTemplate restTemplate;

    public Company addCompany(Company company) {
        return restTemplate.postForObject(
                URL_Company,
                company,
                Company.class
        );
    }

    public Company[] getAllCompanies() {
        return restTemplate.getForObject(
                URL_Company,
                Company[].class
        );
    }

    public Company getCompanyById(Integer id) {
        try {
            return restTemplate.getForObject(
                    URL_Company + "/" + id,
                    Company.class
            );
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    public Company deleteCompanyById(Integer id) {
        Company company = getCompanyById(id);
        if (company == null) {
            return null;
        }
        restTemplate.delete(URL_Company + "/" + id);
        restTemplate.delete(URL_USERS + "/company/" + id);
        return company;
    }

    public Company editCompany(Company company) {
        ResponseEntity<Company> response = restTemplate.exchange(
                URL_Company,
                HttpMethod.PUT,
                new HttpEntity<>(company),
                Company.class
        );
        return response.getStatusCode().value() == 200 ? response.getBody() : null;
    }
}
