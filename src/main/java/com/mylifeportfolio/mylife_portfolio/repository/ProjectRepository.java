package com.mylifeportfolio.mylife_portfolio.repository;

import com.mylifeportfolio.mylife_portfolio.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByUserUserId(Long userId);

    long countByUserUserId(Long userId);

    long countByUserUserIdAndStatus(Long userId, String status);
}
