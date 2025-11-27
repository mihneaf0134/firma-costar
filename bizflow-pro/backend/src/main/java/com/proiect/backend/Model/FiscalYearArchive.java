package com.proiect.backend.Model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "fiscal_year_archives",
        uniqueConstraints = @UniqueConstraint(columnNames = {"company_id", "fiscal_year"})
)
public class FiscalYearArchive {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @Column(name = "fiscal_year", nullable = false)
    private Integer fiscalYear;

    private BigDecimal totalRevenue;
    private BigDecimal totalSpend;
    private BigDecimal totalSavings;
    private BigDecimal netProfit;

    private Boolean isAudited = false;
    private LocalDateTime archivedAt = LocalDateTime.now();

    // Getters and Setters omitted for brevity
}
