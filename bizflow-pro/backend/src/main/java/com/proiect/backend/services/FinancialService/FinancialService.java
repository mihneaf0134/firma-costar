package com.proiect.backend.services.FinancialService;

import com.proiect.backend.dto.CompanyDTO.DashboardStatsDTO;
import com.proiect.backend.dto.CompanyDTO.FinancialRecordDTO;

import java.util.List;

public interface FinancialService {

    FinancialRecordDTO addOrUpdateRecord(String username, FinancialRecordDTO dto);

    List<FinancialRecordDTO> getAllRecords(String username);

    DashboardStatsDTO getDashboardStatistics(String username);
}