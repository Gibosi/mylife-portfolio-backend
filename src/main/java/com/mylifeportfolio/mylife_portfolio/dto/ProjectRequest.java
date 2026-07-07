package com.mylifeportfolio.mylife_portfolio.dto;

import jakarta.persistence.ElementCollection;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class ProjectRequest {

    private String title;
    private String description;
    @ElementCollection
    private List<String> technologies;
    private String projectUrl;
    private String githubUrl;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
}
