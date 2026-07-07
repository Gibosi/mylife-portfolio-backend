package com.mylifeportfolio.mylife_portfolio.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RequestResetRequest {

    // Username or email
    @NotBlank
    private String contact;
}
