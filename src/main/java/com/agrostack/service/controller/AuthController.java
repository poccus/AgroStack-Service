package com.agrostack.service.controller;

import com.agrostack.service.dto.LoginRequest;
import com.agrostack.service.dto.LoginResponse;
import com.agrostack.service.dto.RegisterRancherRequest;
import com.agrostack.service.entity.User;
import com.agrostack.service.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Auth endpoints")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Login and get JWT token")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Register a new Rancher (Admin only)")
    public ResponseEntity<User> registerRancher(@Valid @RequestBody RegisterRancherRequest request) {
        User user = authService.registerRancher(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
