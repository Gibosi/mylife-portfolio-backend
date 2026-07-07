package com.mylifeportfolio.mylife_portfolio.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class IncomeRequest {

    private BigDecimal amount;

    private String category;

    private String source;

    private LocalDate dateReceived;

    private String notes;

}