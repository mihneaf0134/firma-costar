package com.proiect.backend.Controllers;

import com.proiect.backend.Model.Company;
import com.proiect.backend.Services.CompanyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("company/")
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

}
