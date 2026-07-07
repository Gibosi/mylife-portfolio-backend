package com.mylifeportfolio.mylife_portfolio.repository;

import com.mylifeportfolio.mylife_portfolio.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUserUserIdOrderByExpenseDateDesc(Long userId);

    @Query("""
SELECT COALESCE(SUM(e.amount),0)
FROM Expense e
WHERE e.user.userId = :userId
""")
    BigDecimal getTotalExpenses(Long userId);

    @Query("""
SELECT COALESCE(SUM(e.amount),0)
FROM Expense e
WHERE e.user.userId = :userId
AND e.expenseDate BETWEEN :startDate AND :endDate
""")
    BigDecimal getExpenseBetweenDates(
            @Param("userId") Long userId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );
}
