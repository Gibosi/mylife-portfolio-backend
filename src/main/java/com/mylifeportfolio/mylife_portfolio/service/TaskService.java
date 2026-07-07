package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.TaskRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Task;
import com.mylifeportfolio.mylife_portfolio.entity.TaskStatus;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;
    private final UserService userService;

    // CREATE
    public String createTask(TaskRequest request) {
        User user = userService.getCurrentUser();

        Task task = new Task();
        task.setUser(user);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setStatus(request.getStatus() != null ? request.getStatus() : TaskStatus.PENDING);
        task.setStartDate(request.getStartDate());
        task.setDueDate(request.getDueDate());
        task.setCreatedAt(LocalDateTime.now());

        repository.save(task);
        return "Task created successfully.";
    }

    // READ ALL
    public List<Task> getMyTasks() {
        User user = userService.getCurrentUser();
        return repository.findByUserUserIdOrderByCreatedAtDesc(user.getUserId());
    }

    // UPDATE (with ownership check)
    public String updateTask(Long id, TaskRequest request) {
        User user = userService.getCurrentUser();
        Task task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found."));
        if (!task.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setStartDate(request.getStartDate());
        task.setDueDate(request.getDueDate());
        task.setStatus(request.getStatus());

        repository.save(task);
        return "Task updated successfully.";
    }

    // DELETE (with ownership check)
    public String deleteTask(Long id) {
        User user = userService.getCurrentUser();
        Task task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found."));
        if (!task.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        repository.delete(task);
        return "Task deleted successfully.";
    }

    // MARK COMPLETE (with ownership check)
    public String markTaskAsCompleted(Long id) {
        User user = userService.getCurrentUser();
        Task task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found."));
        if (!task.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        if (task.getStatus() == TaskStatus.COMPLETED) {
            return "Task is already completed.";
        }
        task.setStatus(TaskStatus.COMPLETED);
        repository.save(task);
        return "Task marked as completed.";
    }

    // GET BY STATUS
    public List<Task> getTasksByStatus(String status) {
        TaskStatus taskStatus;
        try {
            taskStatus = TaskStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid task status. Use: PENDING, IN_PROGRESS, COMPLETED");
        }
        User user = userService.getCurrentUser();
        return repository.findByUserUserIdAndStatus(user.getUserId(), taskStatus);
    }
}
