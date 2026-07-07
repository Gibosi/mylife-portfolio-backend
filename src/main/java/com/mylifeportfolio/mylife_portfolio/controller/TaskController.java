package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.TaskRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Task;
import com.mylifeportfolio.mylife_portfolio.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping
    public String createTask(@RequestBody TaskRequest request) {
        return service.createTask(request);
    }

    @GetMapping
    public List<Task> getMyTasks() {
        return service.getMyTasks();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateTask(@PathVariable Long id, @RequestBody TaskRequest request) {
        return ResponseEntity.ok(service.updateTask(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        return ResponseEntity.ok(service.deleteTask(id));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<String> markTaskAsCompleted(@PathVariable Long id) {
        return ResponseEntity.ok(service.markTaskAsCompleted(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable String status) {
        return ResponseEntity.ok(service.getTasksByStatus(status));
    }
}
