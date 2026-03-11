package com.agrostack.service.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class FarmResponse {
    private UUID id;
    private String name;
    private String location;
    private String adminEmail;
    private LocalDateTime createdAt;
}
