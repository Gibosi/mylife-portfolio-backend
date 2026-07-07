package com.mylifeportfolio.mylife_portfolio.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="tasks")
@Data
public class Task {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    @Column(nullable=false)
    private String title;

    @Column(length=1000)
    private String description;

    private String priority;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    private LocalDate startDate;

    private LocalDate dueDate;

    private LocalDateTime createdAt;

}