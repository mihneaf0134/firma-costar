package com.proiect.backend.dto.CompanyDTO;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class DashboardStatsDTO {

    private BigDecimal totalRevenueYTD;
    private BigDecimal netProfitYTD;
    private BigDecimal totalSavingsYTD;
    private BigDecimal projectedTaxLiability;

    private List<String> chartLabels;
    private List<BigDecimal> revenueData;
    private List<BigDecimal> spendData;
    private List<BigDecimal> profitData;
}
