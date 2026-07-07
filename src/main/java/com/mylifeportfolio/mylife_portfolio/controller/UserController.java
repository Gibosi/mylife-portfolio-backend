package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.UserResponse;
import com.mylifeportfolio.mylife_portfolio.dto.UserSettingsRequest;
import com.mylifeportfolio.mylife_portfolio.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    // GET current user's account info (used by the header + settings page)
    @GetMapping("/me")
    public UserResponse getCurrentUser() {
        return service.getCurrentUserResponse();
    }

    // UPDATE settings (email / language / timezone)
    @PutMapping("/settings")
    public UserResponse updateSettings(@RequestBody UserSettingsRequest request) {
        return service.updateSettings(request);
    }

    // DELETE account
    @DeleteMapping("/me")
    public String deleteAccount() {
        return service.deleteAccount();
    }
}
