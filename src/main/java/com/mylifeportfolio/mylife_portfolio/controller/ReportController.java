package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.ReportResponse;
import com.mylifeportfolio.mylife_portfolio.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService service;

    // `date` is an optional reference point within the desired period:
    // daily -> that exact date, weekly -> any date in that week,
    // monthly -> any date in that month, yearly -> any date in that year.
    // Defaults to today when omitted, so existing calls keep working.
    @GetMapping("/{type}")
    public ReportResponse generateReport(
            @PathVariable String type,
            @RequestParam(required = false) String date) {

        return service.generateReport(type, date);
    }
}
