package com.mylifeportfolio.mylife_portfolio.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "certificates")
@Data
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long certificateId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 150)
    private String issuingOrganization;

    private LocalDate issueDate;

    private LocalDate expiryDate;

    @Column(length = 200)
    private String credentialId;

    private String credentialUrl;

    // Relative path under /uploads for an uploaded PDF, e.g. "certificates/abc123_cert.pdf"
    private String documentPath;
}
