package com.mylifeportfolio.mylife_portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class DashboardResponse {

    private long totalTasks;
    private long completedTasks;
    private long pendingTasks;
    private long inProgressTasks;

    private long totalProjects;
    private long completedProjects;

    private long totalSkills;
    private long totalEducation;
    private long totalExperience;
    private long totalCertificates;

    private BigDecimal totalIncome;
    private BigDecimal totalExpenses;
    private BigDecimal balance;
}
