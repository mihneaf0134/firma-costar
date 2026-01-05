package com.proiect.backend.services.FinancialService;

import com.proiect.backend.dto.CompanyDTO.DashboardStatsDTO;
import com.proiect.backend.dto.CompanyDTO.FinancialRecordDTO;
import com.proiect.backend.model.Company;
import com.proiect.backend.model.MonthlyFinancialRecord;
import com.proiect.backend.model.User;
import com.proiect.backend.repositories.MonthlyFinancialRecordRepository;
import com.proiect.backend.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FinancialServiceImpl implements FinancialService{

    private final MonthlyFinancialRecordRepository recordRepository;
    private final UserRepository userRepository;

    public FinancialServiceImpl(MonthlyFinancialRecordRepository recordRepository, UserRepository userRepository) {
        this.recordRepository = recordRepository;
        this.userRepository = userRepository;
    }


    @Transactional
    public FinancialRecordDTO addOrUpdateRecord(String username, FinancialRecordDTO dto) {
        User user = userRepository.findByUsernameOrEmail(username, username);
        Company company = user.getCompany();

        MonthlyFinancialRecord record = recordRepository.findByCompanyIdOrderByReportingDateDesc(company.getId())
                .stream()
                .filter(r -> r.getReportingDate().isEqual(dto.getReportingDate()))
                .findFirst()
                .orElse(new MonthlyFinancialRecord());

        if (Boolean.TRUE.equals(record.getLocked())) {
            throw new RuntimeException("Cannot edit a locked record.");
        }

        record.setCompany(company);
        record.setReportingDate(dto.getReportingDate());
        record.setRevenue(dto.getRevenue() != null ? dto.getRevenue() : BigDecimal.ZERO);
        record.setCogs(dto.getCogs() != null ? dto.getCogs() : BigDecimal.ZERO);
        record.setOpex(dto.getOpex() != null ? dto.getOpex() : BigDecimal.ZERO);
        record.setTaxLiability(dto.getTaxLiability() != null ? dto.getTaxLiability() : BigDecimal.ZERO);
        record.setTaxesPaid(dto.getTaxesPaid() != null ? dto.getTaxesPaid() : BigDecimal.ZERO);
        record.setBudgetedSpend(dto.getBudgetedSpend() != null ? dto.getBudgetedSpend() : BigDecimal.ZERO);

        if(dto.getStatus() != null) record.setStatus(dto.getStatus());

        BigDecimal calculatedActualSpend = record.getCogs()
                .add(record.getOpex())
                .add(record.getTaxesPaid());
        record.setActualSpend(calculatedActualSpend);

        MonthlyFinancialRecord saved = recordRepository.save(record);

        return mapToDTO(saved);
    }

    public List<FinancialRecordDTO> getAllRecords(String username) {
        User user = userRepository.findByUsernameOrEmail(username, username);

        return recordRepository.findByCompanyIdOrderByReportingDateDesc(user.getCompany().getId())
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }


    public DashboardStatsDTO getDashboardStatistics(String username) {
        User user = userRepository.findByUsernameOrEmail(username, username);
        List<MonthlyFinancialRecord> records = recordRepository.findByCompanyIdOrderByReportingDateDesc(user.getCompany().getId());

        records.sort(Comparator.comparing(MonthlyFinancialRecord::getReportingDate));

        BigDecimal totalRevenue = records.stream().map(MonthlyFinancialRecord::getRevenue).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalSpend = records.stream().map(MonthlyFinancialRecord::getActualSpend).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalTaxLiability = records.stream().map(MonthlyFinancialRecord::getTaxLiability).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalBudget = records.stream().map(MonthlyFinancialRecord::getBudgetedSpend).reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalSavings = totalBudget.subtract(totalSpend);

        BigDecimal netProfit = totalRevenue.subtract(totalSpend);

        List<String> labels = new ArrayList<>();
        List<BigDecimal> revenueData = new ArrayList<>();
        List<BigDecimal> spendData = new ArrayList<>();
        List<BigDecimal> profitData = new ArrayList<>();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM yyyy");

        for (MonthlyFinancialRecord r : records) {
            labels.add(r.getReportingDate().format(formatter));
            revenueData.add(r.getRevenue());
            spendData.add(r.getActualSpend());

            profitData.add(r.getRevenue().subtract(r.getActualSpend()));
        }

        return DashboardStatsDTO.builder()
                .totalRevenueYTD(totalRevenue)
                .netProfitYTD(netProfit)
                .totalSavingsYTD(totalSavings)
                .projectedTaxLiability(totalTaxLiability)
                .chartLabels(labels)
                .revenueData(revenueData)
                .spendData(spendData)
                .profitData(profitData)
                .build();
    }

    private FinancialRecordDTO mapToDTO(MonthlyFinancialRecord r) {
        FinancialRecordDTO dto = new FinancialRecordDTO();
        dto.setId(r.getId());
        dto.setReportingDate(r.getReportingDate());
        dto.setRevenue(r.getRevenue());
        dto.setCogs(r.getCogs());
        dto.setOpex(r.getOpex());
        dto.setTaxLiability(r.getTaxLiability());
        dto.setTaxesPaid(r.getTaxesPaid());
        dto.setBudgetedSpend(r.getBudgetedSpend());
        dto.setActualSpend(r.getActualSpend());
        dto.setStatus(r.getStatus());
        dto.setLocked(r.getLocked());
        dto.setCurrency(r.getCurrency());

        dto.setCompany(r.getCompany());
        dto.setNetProfit(r.getRevenue().subtract(r.getActualSpend()));
        dto.setCostSavings(r.getCostSavings());

        return dto;
    }
}