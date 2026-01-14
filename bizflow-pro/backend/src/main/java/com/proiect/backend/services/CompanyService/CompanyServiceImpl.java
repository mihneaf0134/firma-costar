package com.proiect.backend.services.CompanyService;

import com.proiect.backend.converters.CompanyConverter;
import com.proiect.backend.dto.CompanyDTO.CompanyDTO;
import com.proiect.backend.dto.CompanyDTO.CompanyUpdateDTO;
import com.proiect.backend.model.Company;
import com.proiect.backend.repositories.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyConverter companyConverter;

    @Override
    public List<CompanyDTO> getCompanies() {
        return companyRepository.findAll().stream()
                .map(companyConverter::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CompanyDTO createCompany(CompanyDTO dto) {
        Company company = companyConverter.toEntity(dto);

        Company savedCompany = companyRepository.save(company);

        return companyConverter.toDTO(savedCompany);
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
    public void deleteCompanyById(Integer id) {
        try {
            if (companyRepository.existsById(id)) {
                companyRepository.deleteById(id);
            } else {
                throw new RuntimeException("Compania nu există.");
            }
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Nu poți șterge această companie! Mai există utilizatori sau date financiare asociate cu ea. Șterge-le pe acelea întâi.");
        }
    }

    @Override
    public CompanyDTO updateCompany(CompanyUpdateDTO companyUpdateDTO) {
        if(companyRepository.existsByName(companyUpdateDTO.getOldName())) {
            Company company = companyRepository.findByName(companyUpdateDTO.getOldName()).orElseThrow();
            company.setName(companyUpdateDTO.getNewName());

            Company updatedCompany = companyRepository.save(company);
            return companyConverter.toDTO(updatedCompany);
        } else {
            throw new RuntimeException("No company found");
        }
    }
}