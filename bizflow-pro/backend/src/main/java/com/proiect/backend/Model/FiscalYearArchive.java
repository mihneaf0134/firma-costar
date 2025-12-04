package com.proiect.backend.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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

    @Column(name = "total_revenue")
    private BigDecimal totalRevenue;

    @Column(name = "total_spend")
    private BigDecimal totalSpend;

    @Column(name = "total_savings")
    private BigDecimal totalSavings;

    @Column(name = "net_profit")
    private BigDecimal netProfit;

    @Column(name = "is_audited")
    private Boolean isAudited = false;

    @Column(name = "archived_at", updatable = false)
    @CreationTimestamp
    private LocalDateTime archivedAt = LocalDateTime.now();

}
