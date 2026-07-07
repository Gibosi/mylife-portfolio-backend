package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.ExpenseRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Expense;
import com.mylifeportfolio.mylife_portfolio.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService service;

    @PostMapping
    public String addExpense(@RequestBody ExpenseRequest request) {
        return service.addExpense(request);
    }

    @GetMapping
    public List<Expense> getMyExpenses() {
        return service.getMyExpenses();
    }

    @PutMapping("/{id}")
    public String updateExpense(@PathVariable Long id, @RequestBody ExpenseRequest request) {
        return service.updateExpense(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id) {
        return service.deleteExpense(id);
    }
}
