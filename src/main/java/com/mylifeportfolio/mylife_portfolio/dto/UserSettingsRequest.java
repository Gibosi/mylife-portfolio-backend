package com.mylifeportfolio.mylife_portfolio.dto;

import lombok.Data;

@Data
public class UserSettingsRequest {
    private String email;
    private String language;
    private String timezone;
}
