package com.proiect.backend.controllers;

import com.proiect.backend.config.JwtUtils;
import com.proiect.backend.model.Company;
import com.proiect.backend.model.MonthlyFinancialRecord;
import com.proiect.backend.model.ReportStatus;
import com.proiect.backend.model.User;
import com.proiect.backend.repositories.MonthlyFinancialRecordRepository;
import com.proiect.backend.repositories.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.Principal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "http://localhost:4200")
public class DataGeneratorController {

    private final MonthlyFinancialRecordRepository recordRepository;
    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private final Random random = new Random();

    public DataGeneratorController(MonthlyFinancialRecordRepository recordRepository, UserRepository userRepository, JwtUtils jwtUtils) {
        this.recordRepository = recordRepository;
        this.userRepository = userRepository;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/generate-data")
    @PreAuthorize("hasAnyAuthority('ROLE_DIRECTOR', 'ROLE_CONTABIL', 'ROLE_ADMIN')")
    @Transactional
    public ResponseEntity<String> generateMockData(Principal principal) {
        String username = principal.getName();
        User user = userRepository.findByUsernameOrEmail(username, username);

        Company company = user.getCompany();

        List<MonthlyFinancialRecord> newRecords = new ArrayList<>();

        for (int i = 0; i < 24; i++) {
            LocalDate date = LocalDate.now().minusMonths(i).withDayOfMonth(1);

            if (recordRepository.existsByCompanyIdAndReportingDate(company.getId(), date)) {
                continue;
            }

            MonthlyFinancialRecord record = createMockRecord(company, date, i);
            newRecords.add(record);
        }

        recordRepository.saveAll(newRecords);

        return ResponseEntity.ok("Successfully generated " + newRecords.size() + " months of financial data.");
    }

    private MonthlyFinancialRecord createMockRecord(Company company, LocalDate date, int monthsAgo) {
        MonthlyFinancialRecord record = new MonthlyFinancialRecord();
        record.setCompany(company);
        record.setReportingDate(date);
        record.setCurrency("USD");


        // 1. Base Revenue (Simulate growth: older months have less revenue)
        // Base: 50,000 + (24 - monthsAgo) * 1000. So revenue grows by 1k/month
        double baseRevenue = 50000 + ((24 - monthsAgo) * 1500);

        // Add random fluctuation +/- 15%
        BigDecimal revenue = generateRandomValue(baseRevenue, 0.15);
        record.setRevenue(revenue);

        // 2. COGS (Cost of Goods Sold) -> Usually ~30-40% of revenue
        BigDecimal cogs = revenue.multiply(BigDecimal.valueOf(0.30 + (random.nextDouble() * 0.10)))
                .setScale(2, RoundingMode.HALF_UP);
        record.setCogs(cogs);

        // 3. OPEX (Operating Expenses) -> Fixed base (10k) + variable part
        double baseOpex = 10000;
        BigDecimal opex = generateRandomValue(baseOpex, 0.05) // Fixed rent/salaries
                .add(revenue.multiply(BigDecimal.valueOf(0.10))); // Marketing/Variable
        record.setOpex(opex.setScale(2, RoundingMode.HALF_UP));

        // 4. Tax Liability -> ~20% of (Revenue - COGS - OPEX)
        BigDecimal grossProfit = revenue.subtract(cogs).subtract(opex);
        BigDecimal taxLiability = grossProfit.max(BigDecimal.ZERO) // No tax if loss
                .multiply(BigDecimal.valueOf(0.20))
                .setScale(2, RoundingMode.HALF_UP);
        record.setTaxLiability(taxLiability);

        // 5. Taxes Paid -> Sometimes we pay exactly, sometimes less/more (mocking reality)
        record.setTaxesPaid(taxLiability);

        // 6. Actual Spend Calculation
        BigDecimal actualSpend = cogs.add(opex).add(taxLiability);
        record.setActualSpend(actualSpend);

        // 7. Budgeting (Simulate over/under budget)
        // Budget is usually Actual Spend +/- 10%
        // If we want "Savings", Budget must be > Actual. If we want "Overspend", Budget < Actual.
        boolean underBudget = random.nextBoolean(); // Randomly decide if good or bad month
        BigDecimal variance = actualSpend.multiply(BigDecimal.valueOf(0.05 + (random.nextDouble() * 0.10))); // 5-15% variance

        BigDecimal budgetedSpend;
        if (underBudget) {
            budgetedSpend = actualSpend.add(variance); // We planned more, spent less (Good!)
        } else {
            budgetedSpend = actualSpend.subtract(variance); // We planned less, spent more (Bad!)
        }
        record.setBudgetedSpend(budgetedSpend.setScale(2, RoundingMode.HALF_UP));

        // 8. Status & Locking
        // Old months (more than 2 months ago) should be VERIFIED and LOCKED
        if (monthsAgo > 2) {
            record.setStatus(ReportStatus.VERIFIED);
            record.setLocked(true);
        } else {
            record.setStatus(ReportStatus.SUBMITTED);
            record.setLocked(false);
        }

        return record;
    }

    private BigDecimal generateRandomValue(double base, double variancePercent) {
        double variance = base * variancePercent;
        double result = base + (random.nextDouble() * variance * 2) - variance; // base +/- variance
        return BigDecimal.valueOf(result).setScale(2, RoundingMode.HALF_UP);
    }
}