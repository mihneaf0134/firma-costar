package com.proiect.backend.converters;

import com.proiect.backend.dto.CompanyDTO.FinancialRecordDTO;
import com.proiect.backend.model.MonthlyFinancialRecord;
import org.springframework.stereotype.Component;

@Component
public class FinancialConverter {
    public FinancialRecordDTO toDTO(MonthlyFinancialRecord record) {
        if (record == null) return null;

        FinancialRecordDTO dto = new FinancialRecordDTO();
        dto.setId(record.getId());
        //dto.setCompanyId(record.getCompany() != null ? record.getCompany().getId() : null);
        dto.setReportingDate(record.getReportingDate());
        dto.setCurrency(record.getCurrency());
        dto.setRevenue(record.getRevenue());
        dto.setCogs(record.getCogs());
        dto.setOpex(record.getOpex());
        dto.setTaxLiability(record.getTaxLiability());
        dto.setTaxesPaid(record.getTaxesPaid());
        dto.setBudgetedSpend(record.getBudgetedSpend());
        dto.setActualSpend(record.getActualSpend());
        dto.setCostSavings(record.getCostSavings());
        dto.setStatus(record.getStatus());
        dto.setLocked(record.getLocked());

        return dto;
    }
    public MonthlyFinancialRecord toEntity(FinancialRecordDTO dto) {
        if (dto == null) return null;

        MonthlyFinancialRecord record = new MonthlyFinancialRecord();
        record.setReportingDate(dto.getReportingDate());
        record.setCurrency(dto.getCurrency() != null ? dto.getCurrency() : "USD");

        record.setRevenue(dto.getRevenue());
        record.setCogs(dto.getCogs());
        record.setOpex(dto.getOpex());
        record.setTaxLiability(dto.getTaxLiability());
        record.setTaxesPaid(dto.getTaxesPaid());
        record.setBudgetedSpend(dto.getBudgetedSpend());
        record.setActualSpend(dto.getActualSpend());
        
        if (dto.getStatus() != null) {
            record.setStatus(dto.getStatus());
        }

        return record;
    }
}
