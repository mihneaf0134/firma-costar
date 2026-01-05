package com.proiect.backend.services.CompanyService;

import com.proiect.backend.dto.CompanyDTO.CompanyUpdateDTO;
import com.proiect.backend.model.Company;

import java.util.List;

public interface CompanyService {

    List<Company> getCompanies();

    Company createCompany(Company company);

    void deleteCompany(String companyName);

    Company updateCompany(CompanyUpdateDTO companyName);

}
