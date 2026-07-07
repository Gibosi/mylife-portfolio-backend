package com.mylifeportfolio.mylife_portfolio.repository;

import com.mylifeportfolio.mylife_portfolio.entity.WorkExperience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkExperienceRepository extends JpaRepository<WorkExperience, Long> {

    List<WorkExperience> findByUserUserId(Long userId);

    long countByUserUserId(Long userId);
}
