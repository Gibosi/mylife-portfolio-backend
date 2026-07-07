package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.DashboardResponse;
import com.mylifeportfolio.mylife_portfolio.entity.TaskStatus;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final SkillRepository skillRepository;
    private final EducationRepository educationRepository;
    private final WorkExperienceRepository workExperienceRepository;
    private final CertificateRepository certificateRepository;
    private final IncomeRepository incomeRepository;
    private final ExpenseRepository expenseRepository;
    private final UserService userService;

    public DashboardResponse getDashboard() {
        User user = userService.getCurrentUser();
        Long uid = user.getUserId();

        long totalTasks      = taskRepository.countByUserUserId(uid);
        long completedTasks  = taskRepository.countByUserUserIdAndStatus(uid, TaskStatus.COMPLETED);
        long pendingTasks    = taskRepository.countByUserUserIdAndStatus(uid, TaskStatus.PENDING);
        long inProgressTasks = taskRepository.countByUserUserIdAndStatus(uid, TaskStatus.IN_PROGRESS);

        long totalProjects     = projectRepository.countByUserUserId(uid);
        long completedProjects = projectRepository.countByUserUserIdAndStatus(uid, "COMPLETED");

        long totalSkills      = skillRepository.countByUserUserId(uid);
        long totalEducation   = educationRepository.countByUserUserId(uid);
        long totalExperience  = workExperienceRepository.countByUserUserId(uid);
        long totalCertificates= certificateRepository.countByUserUserId(uid);

        BigDecimal totalIncome   = incomeRepository.getTotalIncome(uid);
        BigDecimal totalExpenses = expenseRepository.getTotalExpenses(uid);
        if (totalIncome == null) totalIncome = BigDecimal.ZERO;
        if (totalExpenses == null) totalExpenses = BigDecimal.ZERO;
        BigDecimal balance       = totalIncome.subtract(totalExpenses);

        return new DashboardResponse(
                totalTasks, completedTasks, pendingTasks, inProgressTasks,
                totalProjects, completedProjects,
                totalSkills, totalEducation, totalExperience, totalCertificates,
                totalIncome, totalExpenses, balance
        );
    }
}
