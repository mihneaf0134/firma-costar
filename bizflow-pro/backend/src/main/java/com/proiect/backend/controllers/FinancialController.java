package com.proiect.backend.controllers;

import com.proiect.backend.dto.CompanyDTO.DashboardStatsDTO;
import com.proiect.backend.dto.CompanyDTO.FinancialRecordDTO;
import com.proiect.backend.services.FinancialService.FinancialServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/financials")
@CrossOrigin(origins = "http://localhost:4200")
public class FinancialController {

    private final FinancialServiceImpl financialService;

    // Notice: We don't need JwtUtils here anymore!
    public FinancialController(FinancialServiceImpl financialService) {
        this.financialService = financialService;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_DIRECTOR', 'ROLE_CONTABIL', 'ROLE_ADMIN')")
    public ResponseEntity<List<FinancialRecordDTO>> getAllRecords(Principal principal) {
        // Principal.getName() automatically returns the username from the token
        return ResponseEntity.ok(financialService.getAllRecords(principal.getName()));
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_DIRECTOR', 'ROLE_CONTABIL')")
    public ResponseEntity<FinancialRecordDTO> saveRecord(
            @RequestBody FinancialRecordDTO dto,
            Principal principal) {
        return ResponseEntity.ok(financialService.addOrUpdateRecord(principal.getName(), dto));
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasAnyAuthority('ROLE_DIRECTOR', 'ROLE_CONTABIL', 'ROLE_ADMIN')")
    public ResponseEntity<DashboardStatsDTO> getDashboardStats(Principal principal) {
        return ResponseEntity.ok(financialService.getDashboardStatistics(principal.getName()));
    }
}