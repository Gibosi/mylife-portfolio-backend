package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.ExpenseRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Expense;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserService userService;

    // CREATE
    public String addExpense(ExpenseRequest request) {
        User user = userService.getCurrentUser();

        Expense expense = new Expense();
        expense.setUser(user);
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setDescription(request.getDescription());
        expense.setPaymentMethod(request.getPaymentMethod());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setNotes(request.getNotes());
        expense.setCreatedAt(LocalDateTime.now());

        expenseRepository.save(expense);
        return "Expense recorded successfully.";
    }

    // READ ALL
    public List<Expense> getMyExpenses() {
        User user = userService.getCurrentUser();
        return expenseRepository.findByUserUserIdOrderByExpenseDateDesc(user.getUserId());
    }

    // UPDATE
    public String updateExpense(Long id, ExpenseRequest request) {
        User user = userService.getCurrentUser();
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found."));
        if (!expense.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }

        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setDescription(request.getDescription());
        expense.setPaymentMethod(request.getPaymentMethod());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setNotes(request.getNotes());

        expenseRepository.save(expense);
        return "Expense updated successfully.";
    }

    // DELETE
    public String deleteExpense(Long id) {
        User user = userService.getCurrentUser();
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found."));
        if (!expense.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        expenseRepository.delete(expense);
        return "Expense deleted successfully.";
    }
}
