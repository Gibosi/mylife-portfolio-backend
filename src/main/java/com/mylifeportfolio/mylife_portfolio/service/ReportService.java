package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.ReportResponse;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.ExpenseRepository;
import com.mylifeportfolio.mylife_portfolio.repository.IncomeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final IncomeRepository incomeRepository;
    private final ExpenseRepository expenseRepository;
    private final UserService userService;

    public ReportResponse generateReport(String type, String referenceDateStr) {

        User user = userService.getCurrentUser();

        LocalDate referenceDate;
        try {
            referenceDate = (referenceDateStr == null || referenceDateStr.isBlank())
                    ? LocalDate.now()
                    : LocalDate.parse(referenceDateStr);
        } catch (Exception e) {
            throw new RuntimeException("Invalid date format. Expected YYYY-MM-DD.");
        }

        LocalDate startDate;
        LocalDate endDate;

        switch (type.toLowerCase()) {

            case "daily":
                startDate = referenceDate;
                endDate = referenceDate;
                break;

            case "weekly":
                startDate = referenceDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                endDate = referenceDate.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
                break;

            case "monthly":
                startDate = referenceDate.withDayOfMonth(1);
                endDate = referenceDate.withDayOfMonth(referenceDate.lengthOfMonth());
                break;

            case "yearly":
                startDate = LocalDate.of(referenceDate.getYear(), 1, 1);
                endDate = LocalDate.of(referenceDate.getYear(), 12, 31);
                break;

            default:
                throw new RuntimeException("Invalid report type.");
        }

        BigDecimal income = incomeRepository.getIncomeBetweenDates(user.getUserId(), startDate, endDate);
        BigDecimal expense = expenseRepository.getExpenseBetweenDates(user.getUserId(), startDate, endDate);

        if (income == null) income = BigDecimal.ZERO;
        if (expense == null) expense = BigDecimal.ZERO;

        BigDecimal balance = income.subtract(expense);

        return new ReportResponse(
                type.toUpperCase(),
                startDate + " to " + endDate,
                income,
                expense,
                balance,
                LocalDateTime.now()
        );
    }
}
