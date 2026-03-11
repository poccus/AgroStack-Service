package com.agrostack.service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.UUID;

@Data
public class RegisterRancherRequest {
    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    private UUID farmId;
}
