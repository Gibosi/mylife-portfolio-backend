package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.*;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.UserRepository;
import com.mylifeportfolio.mylife_portfolio.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    // REGISTER
    public String register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists.");
        }
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists.");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));

        userRepository.save(user);
        return "User registered successfully.";
    }

    // LOGIN
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername()).orElse(null);

        if (user == null || !encoder.matches(request.getPassword(), user.getPassword())) {
            return new LoginResponse(false, "Invalid username or password.", null, null, null, null);
        }

        String token = JwtUtil.generateToken(user.getUsername());
        return new LoginResponse(true, "Login successful.", token, user.getUserId(), user.getUsername(), user.getEmail());
    }

    // GET CURRENT USER FROM JWT CONTEXT
    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found."));
    }

    // SAFE VIEW FOR THE FRONTEND
    public UserResponse getCurrentUserResponse() {
        User user = getCurrentUser();
        return new UserResponse(user.getUserId(), user.getUsername(), user.getEmail(), user.getLanguage(), user.getTimezone());
    }

    // UPDATE SETTINGS (email / language / timezone)
    public UserResponse updateSettings(UserSettingsRequest request) {
        User user = getCurrentUser();

        if (request.getEmail() != null && !request.getEmail().isBlank()
                && !request.getEmail().equals(user.getEmail())) {
            userRepository.findByEmail(request.getEmail()).ifPresent(existing -> {
                throw new RuntimeException("Email already in use.");
            });
            user.setEmail(request.getEmail());
        }
        if (request.getLanguage() != null && !request.getLanguage().isBlank()) {
            user.setLanguage(request.getLanguage());
        }
        if (request.getTimezone() != null && !request.getTimezone().isBlank()) {
            user.setTimezone(request.getTimezone());
        }

        userRepository.save(user);
        return new UserResponse(user.getUserId(), user.getUsername(), user.getEmail(), user.getLanguage(), user.getTimezone());
    }

    // CHANGE PASSWORD (authenticated)
    public String changePassword(ChangePasswordRequest request) {
        User user = getCurrentUser();

        if (!encoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new RuntimeException("Current password is incorrect.");
        }

        user.setPassword(encoder.encode(request.getNewPassword()));
        userRepository.save(user);
        return "Password changed successfully.";
    }

    // DELETE ACCOUNT
    public String deleteAccount() {
        User user = getCurrentUser();
        userRepository.delete(user);
        return "Account deleted successfully.";
    }

    // ===================== FORGOT PASSWORD =====================

    // STEP 1: request a reset code (by username or email)
    public String requestPasswordReset(RequestResetRequest request) {
        Optional<User> match = userRepository.findByUsername(request.getContact())
                .or(() -> userRepository.findByEmail(request.getContact()));

        // Always return the same generic message whether or not the account
        // exists, so this endpoint can't be used to enumerate registered users.
        String genericMessage = "If an account exists, a verification code has been sent.";

        if (match.isEmpty()) {
            return genericMessage;
        }

        User user = match.get();
        String code = String.format("%06d", ThreadLocalRandom.current().nextInt(0, 1_000_000));
        user.setResetCode(code);
        user.setResetCodeExpiry(LocalDateTime.now().plusMinutes(15));
        userRepository.save(user);

        // NOTE: There is no email/SMS provider wired up yet, so the code is
        // logged server-side instead of actually being sent. Swap this out
        // for a real mail/SMS service before shipping to real users.
        System.out.println("[DEV ONLY] Password reset code for " + user.getUsername() + ": " + code);

        return genericMessage;
    }

    // STEP 2: verify code + set new password
    public String resetPassword(ResetPasswordRequest request) {
        User user = userRepository.findByUsername(request.getContact())
                .or(() -> userRepository.findByEmail(request.getContact()))
                .orElseThrow(() -> new RuntimeException("Invalid code or contact."));

        if (user.getResetCode() == null
                || !user.getResetCode().equals(request.getCode())
                || user.getResetCodeExpiry() == null
                || user.getResetCodeExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Invalid or expired verification code.");
        }

        user.setPassword(encoder.encode(request.getNewPassword()));
        user.setResetCode(null);
        user.setResetCodeExpiry(null);
        userRepository.save(user);

        return "Password successfully reset.";
    }
}
