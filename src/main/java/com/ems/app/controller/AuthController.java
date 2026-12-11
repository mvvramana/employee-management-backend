package com.ems.app.controller;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.app.dto.ApiResponse;
import com.ems.app.dto.AuthRequestDto;
import com.ems.app.dto.AuthResponseDto;
import com.ems.app.dto.UserProfileResponseDto;
import com.ems.app.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponseDto>> login(
            @Valid @RequestBody AuthRequestDto request) {

        log.info("Login request received for username: {}", request.getUsername());

        AuthResponseDto response = authService.login(request);

        return ResponseEntity.ok(
                ApiResponse.<AuthResponseDto>builder()
                        .success(true)
                        .message("Login successful")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserProfileResponseDto>> getCurrentUser(
            Authentication authentication) {

        log.info("Fetching current user profile: {}", authentication.getName());

        UserProfileResponseDto profile = UserProfileResponseDto.builder()
                .username(authentication.getName())
                .roles(authentication.getAuthorities().stream()
                        .map(authority -> authority.getAuthority())
                        .toList())
                .build();

        return ResponseEntity.ok(
                ApiResponse.<UserProfileResponseDto>builder()
                        .success(true)
                        .message("User details retrieved successfully")
                        .data(profile)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }
}
