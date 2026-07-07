package com.mylifeportfolio.mylife_portfolio.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "education")
@Data
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long educationId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 150)
    private String institution;

    @Column(length = 100)
    private String level;

    @Column(length = 150)
    private String program;

    private Integer startYear;

    private Integer endYear;

    @Column(length = 20)
    private String grade;

    @Column(length = 200)
    private String reference;

}