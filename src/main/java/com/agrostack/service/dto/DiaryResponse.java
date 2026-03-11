package com.agrostack.service.dto;

import com.agrostack.service.enums.Weather;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class DiaryResponse {
    private UUID id;
    private UUID cowId;
    private LocalDate date;
    private Weather weather;
    private String observations;
    private String tasksDone;
    private List<String> photoUrls;
    private String createdByEmail;
    private LocalDateTime createdAt;
}
