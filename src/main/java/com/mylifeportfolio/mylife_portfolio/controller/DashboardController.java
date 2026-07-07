package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.DashboardResponse;
import com.mylifeportfolio.mylife_portfolio.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping
    public DashboardResponse getDashboard() {
        return service.getDashboard();
    }
}
