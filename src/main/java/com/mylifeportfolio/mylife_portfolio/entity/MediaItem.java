package com.mylifeportfolio.mylife_portfolio.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "media_items")
@Data
public class MediaItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mediaId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String fileName;

    // Relative path under /uploads, e.g. "gallery/abc123_photo.jpg"
    @Column(nullable = false)
    private String filePath;

    // photo, video, document ...
    private String category;

    private String caption;

    private Long fileSizeBytes;

    private LocalDateTime uploadedAt;
}
