package com.proiect.backend.services.CompanyService;


import com.proiect.backend.dto.CompanyDTO.CompanyUpdateDTO;
import com.proiect.backend.model.Company;
import com.proiect.backend.repositories.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }


    @Override
    public List<Company> getCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public Company createCompany(Company company) {
        return companyRepository.save(company);
    }

    @Override
    public void deleteCompany(String companyName) {

        try {
            companyRepository.delete(companyRepository.findByName(companyName).orElseThrow());
        } catch (RuntimeException e) {
            throw new RuntimeException("FIRMA NU POATE FI STEARSA DACA SUNT CONTABILI CARE LUCREAZA LA EA");
        }

    }

    @Override
    public Company updateCompany(CompanyUpdateDTO companyUpdateDTO) {

        if(companyRepository.existsByName(companyUpdateDTO.getOldName()))
        {
            Company company = companyRepository.findByName(companyUpdateDTO.getOldName()).orElseThrow();
            company.setName(companyUpdateDTO.getNewName());
            return companyRepository.save(company);

        }
        else {
            throw new RuntimeException("No company found");
        }

    }


}
