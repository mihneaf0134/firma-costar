package com.proiect.backend.dto.CompanyDTO;

import com.proiect.backend.model.Company;
import com.proiect.backend.model.ReportStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class FinancialRecordDTO {
    private Integer id;
    private Company company;

    private LocalDate reportingDate;
    private String currency;

    private BigDecimal revenue;
    private BigDecimal cogs;
    private BigDecimal opex;

    private BigDecimal taxLiability;
    private BigDecimal taxesPaid;

    private BigDecimal budgetedSpend;
    private BigDecimal actualSpend;
    private BigDecimal costSavings;

    private BigDecimal netProfit;


    private ReportStatus status;
    private Boolean locked;
}