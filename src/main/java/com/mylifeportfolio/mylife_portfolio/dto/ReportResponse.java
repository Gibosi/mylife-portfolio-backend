package com.mylifeportfolio.mylife_portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ReportResponse {

    private String reportType;

    private String period;

    private BigDecimal totalIncome;

    private BigDecimal totalExpenses;

    private BigDecimal balance;

    private LocalDateTime generatedAt;


}
