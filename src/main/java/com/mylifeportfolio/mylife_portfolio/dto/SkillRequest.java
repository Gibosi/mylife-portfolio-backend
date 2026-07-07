package com.mylifeportfolio.mylife_portfolio.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class SkillRequest {

    @JsonProperty("skill_name")
    private String skillName;

    private String category;

    private String proficiency;

    private Integer yearsOfExperience;

}