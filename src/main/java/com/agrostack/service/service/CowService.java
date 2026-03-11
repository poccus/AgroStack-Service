package com.agrostack.service.service;

import com.agrostack.service.dto.CowRequest;
import com.agrostack.service.dto.CowResponse;
import com.agrostack.service.entity.Cow;
import com.agrostack.service.entity.Farm;
import com.agrostack.service.repository.CowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CowService {

    private final CowRepository cowRepository;
    private final FarmService farmService;

    public List<CowResponse> getCowsByFarm(UUID farmId) {
        Farm farm = farmService.getFarmEntity(farmId);
        return cowRepository.findByFarm(farm).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public CowResponse getCowById(UUID farmId, UUID cowId) {
        Farm farm = farmService.getFarmEntity(farmId);
        Cow cow = cowRepository.findByIdAndFarm(cowId, farm)
                .orElseThrow(() -> new IllegalArgumentException("Cow not found"));
        return toResponse(cow);
    }

    public CowResponse createCow(UUID farmId, CowRequest request) {
        Farm farm = farmService.getFarmEntity(farmId);
        Cow cow = Cow.builder()
                .name(request.getName())
                .breed(request.getBreed())
                .birthDate(request.getBirthDate())
                .currentWeightKg(request.getCurrentWeightKg())
                .farm(farm)
                .build();
        return toResponse(cowRepository.save(cow));
    }

    public CowResponse updateCow(UUID farmId, UUID cowId, CowRequest request) {
        Farm farm = farmService.getFarmEntity(farmId);
        Cow cow = cowRepository.findByIdAndFarm(cowId, farm)
                .orElseThrow(() -> new IllegalArgumentException("Cow not found"));
        cow.setName(request.getName());
        if (request.getBreed() != null) cow.setBreed(request.getBreed());
        if (request.getBirthDate() != null) cow.setBirthDate(request.getBirthDate());
        if (request.getCurrentWeightKg() != null) cow.setCurrentWeightKg(request.getCurrentWeightKg());
        return toResponse(cowRepository.save(cow));
    }

    public Cow getCowEntity(UUID farmId, UUID cowId) {
        Farm farm = farmService.getFarmEntity(farmId);
        return cowRepository.findByIdAndFarm(cowId, farm)
                .orElseThrow(() -> new IllegalArgumentException("Cow not found"));
    }

    private CowResponse toResponse(Cow cow) {
        CowResponse response = new CowResponse();
        response.setId(cow.getId());
        response.setName(cow.getName());
        response.setBreed(cow.getBreed());
        response.setBirthDate(cow.getBirthDate());
        response.setCurrentWeightKg(cow.getCurrentWeightKg());
        response.setFarmId(cow.getFarm().getId());
        response.setCreatedAt(cow.getCreatedAt());
        return response;
    }
}
