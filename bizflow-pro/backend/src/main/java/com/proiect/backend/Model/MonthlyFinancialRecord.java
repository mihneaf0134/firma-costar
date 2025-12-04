package com.proiect.backend.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "monthly_financial_records",
        uniqueConstraints = @UniqueConstraint(columnNames = {"company_id", "reporting_date"})
)
public class MonthlyFinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @Column(name = "reporting_date", nullable = false)
    private LocalDate reportingDate;

    @Column(length = 3, nullable = false)
    private String currency = "USD";

    @Column(nullable = false)
    private BigDecimal revenue = BigDecimal.ZERO;

    @Column(nullable = false)
    private BigDecimal cogs = BigDecimal.ZERO;

    @Column(nullable = false)
    private BigDecimal opex = BigDecimal.ZERO;

    @Column(name = "tax_liability", nullable = false)
    private BigDecimal taxLiability = BigDecimal.ZERO;

    @Column(name = "taxes_paid", nullable = false)
    private BigDecimal taxesPaid = BigDecimal.ZERO;

    @Column(name = "budgeted_spend", nullable = false)
    private BigDecimal budgetedSpend = BigDecimal.ZERO;

    @Column(name = "actual_spend", nullable = false)
    private BigDecimal actualSpend = BigDecimal.ZERO;

    @Transient
    private BigDecimal costSavings;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReportStatus status = ReportStatus.DRAFT;

    private Boolean locked = false;

    @Column(name = "created_at", updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt = LocalDateTime.now();

    public BigDecimal getCostSavings() {
        return budgetedSpend.subtract(actualSpend);
    }
}
