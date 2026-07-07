package com.mylifeportfolio.mylife_portfolio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ResetPasswordRequest {

    @NotBlank
    private String contact;

    @NotBlank
    private String code;

    @NotBlank
    @Size(min = 6, message = "New password must be at least 6 characters.")
    private String newPassword;
}
