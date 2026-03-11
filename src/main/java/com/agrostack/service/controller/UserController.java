package com.agrostack.service.controller;

import com.agrostack.service.dto.UpdateProfileRequest;
import com.agrostack.service.entity.User;
import com.agrostack.service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "User profile endpoints")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    @Operation(summary = "Get current user profile")
    public ResponseEntity<User> getCurrentUser(Principal principal) {
        return ResponseEntity.ok(userService.getCurrentUser(principal.getName()));
    }

    @PutMapping("/me")
    @Operation(summary = "Update current user profile")
    public ResponseEntity<User> updateProfile(@RequestBody UpdateProfileRequest request, Principal principal) {
        return ResponseEntity.ok(userService.updateProfile(principal.getName(), request));
    }

    @PostMapping("/me/picture")
    @Operation(summary = "Upload profile picture to S3")
    public ResponseEntity<User> uploadProfilePicture(@RequestParam("file") MultipartFile file, Principal principal) {
        return ResponseEntity.ok(userService.uploadProfilePicture(principal.getName(), file));
    }
}
