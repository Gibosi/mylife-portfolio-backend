package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.BalanceResponse;
import com.mylifeportfolio.mylife_portfolio.service.FinanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/finance")
@RequiredArgsConstructor
public class FinanceController {

    private final FinanceService service;

    @GetMapping("/balance")
    public BalanceResponse getBalance() {

        return service.getBalance();

    }

}