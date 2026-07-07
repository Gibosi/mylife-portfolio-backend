package com.mylifeportfolio.mylife_portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class BalanceResponse {

    private BigDecimal totalIncome;

    private BigDecimal totalExpenses;

    private BigDecimal balance;

}