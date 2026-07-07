package com.mylifeportfolio.mylife_portfolio.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "skills")
@Data
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long skillId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    private String skillName;

    @Column(length = 100)
    private String category;

    @Column(length = 50)
    private String proficiency;

    private Integer yearsOfExperience;

}