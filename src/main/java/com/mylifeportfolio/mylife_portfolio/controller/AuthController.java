package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.*;
import com.mylifeportfolio.mylife_portfolio.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService service;

    // ==========================
    // Register
    // ==========================

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public String register(@Valid @RequestBody RegisterRequest request) {

        return service.register(request);

    }

    // ==========================
    // Login
    // ==========================

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        return service.login(request);

    }

    // ==========================
    // Change password (authenticated)
    // ==========================

    @PutMapping("/change-password")
    public String changePassword(@Valid @RequestBody ChangePasswordRequest request) {

        return service.changePassword(request);

    }

    // ==========================
    // Forgot password: step 1 - request a code
    // ==========================

    @PostMapping("/request-reset")
    public String requestReset(@Valid @RequestBody RequestResetRequest request) {

        return service.requestPasswordReset(request);

    }

    // ==========================
    // Forgot password: step 2 - verify code + set new password
    // ==========================

    @PostMapping("/reset-password")
    public String resetPassword(@Valid @RequestBody ResetPasswordRequest request) {

        return service.resetPassword(request);

    }

}
