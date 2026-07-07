package com.mylifeportfolio.mylife_portfolio.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class WorkExperienceRequest {

    private String company;
    @JsonProperty("job_title")
    private String jobTitle;

    private String employmentType;

    private String location;

    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean currentlyWorking;

    private String responsibilities;

}