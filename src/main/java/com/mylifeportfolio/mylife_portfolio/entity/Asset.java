package com.mylifeportfolio.mylife_portfolio.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "assets")
@Data
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long assetId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 200)
    private String name;

    // Real Estate / Land, Vehicle, Farm / Agriculture, Electronics / Tech, Other Physical Asset
    private String category;

    @Column(precision = 15, scale = 2)
    private BigDecimal estimatedValue;

    private LocalDate acquisitionDate;

    private String location;

    // Purchased, Inherited, Gifted, Business/Investment
    private String sourceOfAcquisition;

    @Column(length = 2000)
    private String notes;

    // Relative path under /uploads, e.g. "assets/abc123_deed.pdf"
    private String documentPath;
}
