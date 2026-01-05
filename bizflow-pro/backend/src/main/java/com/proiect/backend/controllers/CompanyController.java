package com.proiect.backend.controllers;

import com.proiect.backend.dto.CompanyDTO.CompanyUpdateDTO;
import com.proiect.backend.model.Company;
import com.proiect.backend.services.CompanyService.CompanyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/company")
public class CompanyController {

    private final CompanyService companyService;


    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping("")
    public ResponseEntity<List<Company>> getCompanies()
    {

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(companyService.getCompanies());

    }


    @PostMapping("")
    public ResponseEntity<Company> postCompanies(@RequestBody Company company)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(companyService.createCompany(company));
    }

    @PreAuthorize("hasAnyRole('DIRECTOR', 'ADMIN')")
    @PatchMapping("")
    public ResponseEntity<Company> updateCompany(@RequestBody CompanyUpdateDTO companyUpdateDTO)
    {
        return ResponseEntity.ok(companyService.updateCompany(companyUpdateDTO));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("")
    public ResponseEntity<?> deleteCompany(@RequestBody String companyName)
    {
        companyService.deleteCompany(companyName);
        return ResponseEntity.ok().build();
    }


}
