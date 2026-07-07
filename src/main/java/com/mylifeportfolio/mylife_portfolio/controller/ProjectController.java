package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.ProjectRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Project;
import com.mylifeportfolio.mylife_portfolio.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService service;

    @PostMapping
    public String addProject(@RequestBody ProjectRequest request) {
        return service.addProject(request);
    }

    @GetMapping
    public List<Project> getMyProjects() {
        return service.getMyProjects();
    }

    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return service.getProjectById(id);
    }

    @PutMapping("/{id}")
    public String updateProject(@PathVariable Long id, @RequestBody ProjectRequest request) {
        return service.updateProject(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {
        return service.deleteProject(id);
    }
}
