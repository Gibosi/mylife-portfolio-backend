package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.IncomeRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Income;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.IncomeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IncomeService {

    private final IncomeRepository incomeRepository;
    private final UserService userService;

    // CREATE
    public String addIncome(IncomeRequest request) {
        User user = userService.getCurrentUser();

        Income income = new Income();
        income.setUser(user);
        income.setAmount(request.getAmount());
        income.setCategory(request.getCategory());
        income.setSource(request.getSource());
        income.setDateReceived(request.getDateReceived());
        income.setNotes(request.getNotes());
        income.setCreatedAt(LocalDateTime.now());

        incomeRepository.save(income);
        return "Income recorded successfully.";
    }

    // READ ALL
    public List<Income> getMyIncome() {
        User user = userService.getCurrentUser();
        return incomeRepository.findByUserUserIdOrderByDateReceivedDesc(user.getUserId());
    }

    // UPDATE
    public String updateIncome(Long id, IncomeRequest request) {
        User user = userService.getCurrentUser();
        Income income = incomeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Income record not found."));
        if (!income.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }

        income.setAmount(request.getAmount());
        income.setCategory(request.getCategory());
        income.setSource(request.getSource());
        income.setDateReceived(request.getDateReceived());
        income.setNotes(request.getNotes());

        incomeRepository.save(income);
        return "Income updated successfully.";
    }

    // DELETE
    public String deleteIncome(Long id) {
        User user = userService.getCurrentUser();
        Income income = incomeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Income record not found."));
        if (!income.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        incomeRepository.delete(income);
        return "Income deleted successfully.";
    }
}
