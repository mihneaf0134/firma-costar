package com.proiect.backend.services.CompanyService;

import com.proiect.backend.dto.CompanyDTO.CompanyDTO;
import com.proiect.backend.dto.CompanyDTO.CompanyUpdateDTO;
import com.proiect.backend.model.Company;

import java.util.List;

public interface CompanyService {

    List<CompanyDTO> getCompanies();

    CompanyDTO createCompany(CompanyDTO dto);

    void deleteCompany(String companyName);

    CompanyDTO updateCompany(CompanyUpdateDTO companyUpdateDTO);
    void deleteCompanyById(Integer id);

}
