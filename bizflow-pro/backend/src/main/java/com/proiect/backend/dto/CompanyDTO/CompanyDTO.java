package com.proiect.backend.dto.CompanyDTO;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CompanyDTO {
    private Integer id;
    private String name;
    private Integer fiscalYearStartMonth;
    private LocalDateTime createdAt;
}