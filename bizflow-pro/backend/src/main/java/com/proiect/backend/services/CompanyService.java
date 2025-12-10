package com.proiect.backend.services;

import com.proiect.backend.model.Company;

import java.util.List;

public interface CompanyService {

    List<Company> getCompanies();

    Company createCompany(Company company);


}
