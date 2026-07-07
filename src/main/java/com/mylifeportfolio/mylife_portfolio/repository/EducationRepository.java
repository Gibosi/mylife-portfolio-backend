package com.mylifeportfolio.mylife_portfolio.repository;

import com.mylifeportfolio.mylife_portfolio.entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EducationRepository extends JpaRepository<Education, Long> {

    List<Education> findByUserUserId(Long userId);

    long countByUserUserId(Long userId);
}
