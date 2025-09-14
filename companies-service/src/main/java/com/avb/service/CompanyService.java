package com.avb.service;

import com.avb.model.Company;
import com.avb.model.CompanyException;
import com.avb.model.User;
import com.avb.repository.CompanyRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class CompanyService {
    private final String URL_USERS = "http://users/api";
    private static final Logger logger = LoggerFactory.getLogger(CompanyService.class);

    @Autowired
    private CompanyRepo repository;

    @Autowired
    private RestTemplate restTemplate;

    /**
     * Возвращает контроллеру список всех организаций
     */
    public List<Company> findAllCompanies() {
        return repository.findAll();
    }

    /**
     * Возвращает контроллеру организацию с заданным id
     *
     * @return Company
     */
    public Company findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * Добавляет организацию в базу данных
     */
    public void addCompany(Company company) {
        logger.info("Service company: {}", company);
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
        repository.save(company);
    }

    /**
     * Удаляет организацию из базы данных
     *
     * @return Company
     */
    public Company deleteCompany(Integer id) {
        Optional<Company> companyOptional = repository.findById(id);
        if (companyOptional.isEmpty()) {
            throw new CompanyException("404", "There is no company with id = " + id + "  in the database!");
        }
        restTemplate.exchange(
                URL_USERS + "/company",
                HttpMethod.DELETE,
                new HttpEntity<>(companyOptional.get()),
                Void.class);

        repository.deleteById(id);
        return companyOptional.get();
    }

    /**
     * Изменяет атрибуты организации в базе данных
     *
     * @return Company
     */
    public Company editCompany(Company company) {

        if (company.getId() == null) {
            throw new CompanyException("404", "There is no company with id = null in the database!");
        }

        Company companyRepo = findById(company.getId());
        if (companyRepo == null) {
            throw new CompanyException("404", "There is no company with id = " +
                    company.getId() +
                    " in the database!");
        }
        if (company.getUsersId().length != companyRepo.getUsersId().length) {
            throw new CompanyException("403",
                    "It is unacceptable to change the list of employees in this operation.");
        }
        checkUsers(company);
        return repository.save(company);
    }


    /**
     * Проверяет принадлежность работников к заданной организации
     */
    private void checkUsers(Company company) {
        logger.info("Company check ...");
        List<Integer> userListId = Arrays.asList(company.getUsersId());

        restTemplate.postForObject(
                URL_USERS + "/check",
                new HttpEntity<>(company),
                Company.class
        );
    }

    /**
     * Перемещает работников из одной организации в другую
     *
     * @param idTransfer
     */
    public void transferUser(Map<String, Integer> idTransfer) {
        Integer idCompanyFrom = idTransfer.get("idCompanyFrom");
        Integer idCompanyTo = idTransfer.get("idCompanyTo");
        Integer idUser = idTransfer.get("idUser");
        Company companyFrom = null;
        Company companyTo = null;

        if (idCompanyFrom != 0) {
            companyFrom = findById(idCompanyFrom);
            if (companyFrom == null) {
                throw new CompanyException("404", "There is no company with id = " +
                        idCompanyFrom +
                        " in the database!");
            }
        }

        if (idCompanyTo != 0) {
            companyTo = findById(idCompanyTo);
            if (companyTo == null) {
                throw new CompanyException("404", "There is no company with id = " +
                        idCompanyTo +
                        " in the database!");
            }
        }

        Integer[] usersId;
        if (idCompanyTo != 0) {
            usersId = addToArray(companyTo.getUsersId(), idUser);
            companyTo.setUsersId(usersId);
            repository.save(companyTo);
        }

        if (idCompanyFrom != 0) {
            usersId = removeFromArray(companyFrom.getUsersId(), idUser);
            companyFrom.setUsersId(usersId);
            repository.save(companyFrom);
        }

    }

    /**
     * Добавляет работника в выбранную организацию
     */
    public void addUser(User user) {
        logger.info("addUser: {}", user);
        if (user.getCompanyId() == null) {
            return;
        }

        if (user.getCompanyId() == 0) {
            return;
        }

        Company company = findById(user.getCompanyId());
        if (company == null) {
            throw new CompanyException("404", "There is no company with id = " +
                    user.getCompanyId() +
                    " in the database!");
        }

        Integer[] usersId = addToArray(company.getUsersId(), user.getId());
        company.setUsersId(usersId);
        repository.save(company);
    }

    /**
     * Удаляет id работника из массива id выбранной организации
     *
     * @param usersId
     * @param idUser
     * @return
     */
    private Integer[] removeFromArray(Integer[] usersId, Integer idUser) {
        List<Integer> listUsersId = new LinkedList<>(Arrays.stream(usersId).toList());
        listUsersId.remove(idUser);
        return listUsersId.toArray(new Integer[0]);
    }

    /**
     * Добавляет id в массив Integer
     *
     * @param usersId
     * @param idUser
     * @return
     */
    private Integer[] addToArray(Integer[] usersId, Integer idUser) {
        List<Integer> listUsersId = new LinkedList<>(Arrays.stream(usersId).toList());
        if (listUsersId.contains(idUser)) {
            return usersId;
        }
        listUsersId.add(idUser);
        return listUsersId.toArray(new Integer[0]);
    }

}
