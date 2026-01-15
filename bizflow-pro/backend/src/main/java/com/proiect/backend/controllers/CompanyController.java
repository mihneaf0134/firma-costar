package com.proiect.backend.controllers;

import com.proiect.backend.dto.CompanyDTO.CompanyDTO;
import com.proiect.backend.dto.CompanyDTO.CompanyUpdateDTO;
import com.proiect.backend.services.CompanyService.CompanyService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @GetMapping
    public ResponseEntity<List<CompanyDTO>> getCompanies() {
        return ResponseEntity.ok(companyService.getCompanies());
    }

    @PostMapping
    public ResponseEntity<CompanyDTO> createCompany(@RequestBody CompanyDTO companyDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(companyService.createCompany(companyDTO));
    }


    @PreAuthorize("hasAnyAuthority('ROLE_DIRECTOR', 'ROLE_ADMIN')")
    @PatchMapping
    public ResponseEntity<CompanyDTO> updateCompany(@RequestBody CompanyUpdateDTO companyUpdateDTO) {
        return ResponseEntity.ok(companyService.updateCompany(companyUpdateDTO));
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Integer id) {
        companyService.deleteCompanyById(id);
        return ResponseEntity.ok().build();
    }
}