package com.agrostack.service.dto;

import com.agrostack.service.enums.Weather;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class DiaryRequest {
    @NotNull
    private LocalDate date;
    private Weather weather;
    private String observations;
    private String tasksDone;
    private List<String> photoUrls;
}
