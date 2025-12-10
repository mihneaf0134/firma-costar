package com.proiect.backend.repositories;

import com.proiect.backend.model.MonthlyFinancialRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MonthlyFinancialRecordRepository extends JpaRepository<MonthlyFinancialRecord, Integer> {
    List<MonthlyFinancialRecord> findByCompanyIdOrderByReportingDateDesc(Integer companyId);
    boolean existsByCompanyIdAndReportingDate(Integer companyId, LocalDate reportingDate);
}
