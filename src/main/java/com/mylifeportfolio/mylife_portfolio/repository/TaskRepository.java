package com.mylifeportfolio.mylife_portfolio.repository;

import com.mylifeportfolio.mylife_portfolio.entity.Task;
import com.mylifeportfolio.mylife_portfolio.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUserUserIdOrderByCreatedAtDesc(Long userId);

    List<Task> findByUserUserIdAndStatus(Long userId, TaskStatus status);

    long countByUserUserId(Long userId);

    long countByUserUserIdAndStatus(Long userId, TaskStatus status);
}
