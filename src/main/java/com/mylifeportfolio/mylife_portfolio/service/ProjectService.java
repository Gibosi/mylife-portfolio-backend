package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.ProjectRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Project;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository repository;
    private final UserService userService;

    // CREATE
    public String addProject(ProjectRequest request) {

        User user = userService.getCurrentUser();

        Project project = new Project();
        project.setUser(user);
        project.setTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setTechnologies(request.getTechnologies());
        project.setProjectUrl(request.getProjectUrl());
        project.setGithubUrl(request.getGithubUrl());
        project.setStartDate(request.getStartDate());
        project.setEndDate(request.getEndDate());
        project.setStatus(request.getStatus());

        repository.save(project);
        return "Project added successfully.";
    }

    // READ ALL
    public List<Project> getMyProjects() {
        User user = userService.getCurrentUser();
        return repository.findByUserUserId(user.getUserId());
    }

    // READ ONE
    public Project getProjectById(Long id) {
        User user = userService.getCurrentUser();
        Project project = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found."));
        if (!project.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        return project;
    }

    // UPDATE
    public String updateProject(Long id, ProjectRequest request) {
        User user = userService.getCurrentUser();
        Project project = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found."));
        if (!project.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }

        project.setTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setTechnologies(request.getTechnologies());
        project.setProjectUrl(request.getProjectUrl());
        project.setGithubUrl(request.getGithubUrl());
        project.setStartDate(request.getStartDate());
        project.setEndDate(request.getEndDate());
        project.setStatus(request.getStatus());

        repository.save(project);
        return "Project updated successfully.";
    }

    // DELETE
    public String deleteProject(Long id) {
        User user = userService.getCurrentUser();
        Project project = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found."));
        if (!project.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        repository.delete(project);
        return "Project deleted successfully.";
    }
}
