package com.agrostack.service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CowRequest {
    @NotBlank
    private String name;
    private String breed;
    private LocalDate birthDate;
    private Double currentWeightKg;
}
