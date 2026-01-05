package com.proiect.backend.converters;

import com.proiect.backend.dto.CompanyDTO.CompanyDTO;
import com.proiect.backend.model.Company;
import org.springframework.stereotype.Component;

@Component
public class CompanyConverter {

    public CompanyDTO toDTO(Company company) {
        if (company == null) return null;

        CompanyDTO dto = new CompanyDTO();
        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setFiscalYearStartMonth(company.getFiscalYearStartMonth());
        dto.setCreatedAt(company.getCreatedAt());

        return dto;
    }
    public Company toEntity(CompanyDTO dto) {
        if (dto == null) return null;

        Company company = new Company();
        company.setName(dto.getName());
        company.setFiscalYearStartMonth(dto.getFiscalYearStartMonth());

        return company;
    }
}
