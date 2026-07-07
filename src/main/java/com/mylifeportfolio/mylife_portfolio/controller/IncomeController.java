package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.IncomeRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Income;
import com.mylifeportfolio.mylife_portfolio.service.IncomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/income")
@RequiredArgsConstructor
public class IncomeController {

    private final IncomeService service;

    @PostMapping
    public String addIncome(@RequestBody IncomeRequest request) {
        return service.addIncome(request);
    }

    @GetMapping
    public List<Income> getMyIncome() {
        return service.getMyIncome();
    }

    @PutMapping("/{id}")
    public String updateIncome(@PathVariable Long id, @RequestBody IncomeRequest request) {
        return service.updateIncome(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteIncome(@PathVariable Long id) {
        return service.deleteIncome(id);
    }
}
