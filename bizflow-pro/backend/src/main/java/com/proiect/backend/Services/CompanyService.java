package com.proiect.backend.Services;

import com.proiect.backend.Model.Company;

import java.util.List;

public interface CompanyService {

    List<Company> getCompanies();

    Company createCompany(Company company);


}
