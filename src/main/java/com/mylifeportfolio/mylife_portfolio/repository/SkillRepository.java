package com.mylifeportfolio.mylife_portfolio.repository;

import com.mylifeportfolio.mylife_portfolio.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillRepository extends JpaRepository<Skill, Long> {

    List<Skill> findByUserUserId(Long userId);

    long countByUserUserId(Long userId);
}
