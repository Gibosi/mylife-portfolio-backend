package com.mylifeportfolio.mylife_portfolio.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseRequest {

    private BigDecimal amount;

    private String category;

    private String description;

    private String paymentMethod;

    private LocalDate expenseDate;

    private String notes;
}