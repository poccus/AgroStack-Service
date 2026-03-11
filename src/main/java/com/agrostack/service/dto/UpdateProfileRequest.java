package com.agrostack.service.dto;

import lombok.Data;

@Data
public class UpdateProfileRequest {
    private String name;
    private String profilePictureUrl;
}
