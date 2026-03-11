package com.agrostack.service.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class CowResponse {
    private UUID id;
    private String name;
    private String breed;
    private LocalDate birthDate;
    private Double currentWeightKg;
    private UUID farmId;
    private LocalDateTime createdAt;
}
