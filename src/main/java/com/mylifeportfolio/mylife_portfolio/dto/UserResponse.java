package com.mylifeportfolio.mylife_portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// Safe, password-free view of a User for the frontend (settings page, header, etc.)
@Data
@AllArgsConstructor
public class UserResponse {
    private Long userId;
    private String username;
    private String email;
    private String language;
    private String timezone;
}
