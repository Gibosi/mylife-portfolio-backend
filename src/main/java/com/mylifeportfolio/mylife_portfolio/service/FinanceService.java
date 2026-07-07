package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.BalanceResponse;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.ExpenseRepository;
import com.mylifeportfolio.mylife_portfolio.repository.IncomeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class FinanceService {

    private final IncomeRepository incomeRepository;
    private final ExpenseRepository expenseRepository;
    private final UserService userService;

    public BalanceResponse getBalance() {

        User user = userService.getCurrentUser();

        BigDecimal income =
                incomeRepository.getTotalIncome(user.getUserId());

        BigDecimal expenses =
                expenseRepository.getTotalExpenses(user.getUserId());

        if (income == null) income = BigDecimal.ZERO;
        if (expenses == null) expenses = BigDecimal.ZERO;

        BigDecimal balance =
                income.subtract(expenses);

        return new BalanceResponse(
                income,
                expenses,
                balance
        );
    }
}