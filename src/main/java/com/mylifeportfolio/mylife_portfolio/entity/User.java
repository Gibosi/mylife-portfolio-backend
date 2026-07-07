package com.mylifeportfolio.mylife_portfolio.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    // ==== Settings page ====
    @Column(nullable = false)
    private String language = "en";

    @Column(nullable = false)
    private String timezone = "Africa/Dar_es_Salaam";

    // ==== Forgot-password flow ====
    private String resetCode;

    private LocalDateTime resetCodeExpiry;
}
