package com.mylifeportfolio.mylife_portfolio.dto;

import lombok.Data;

@Data
public class EducationRequest {

    private String institution;

    private String level;

    private String program;

    private Integer startYear;

    private Integer endYear;

    private String grade;

    private String reference;

}