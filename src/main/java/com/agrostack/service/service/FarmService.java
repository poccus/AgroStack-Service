package com.agrostack.service.service;

import com.agrostack.service.dto.FarmRequest;
import com.agrostack.service.dto.FarmResponse;
import com.agrostack.service.entity.Farm;
import com.agrostack.service.entity.User;
import com.agrostack.service.repository.FarmRepository;
import com.agrostack.service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FarmService {

    private final FarmRepository farmRepository;
    private final UserRepository userRepository;

    public List<FarmResponse> getAllFarms() {
        return farmRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public FarmResponse getFarmById(UUID id) {
        Farm farm = farmRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Farm not found"));
        return toResponse(farm);
    }

    public FarmResponse createFarm(FarmRequest request, String adminEmail) {
        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Farm farm = Farm.builder()
                .name(request.getName())
                .location(request.getLocation())
                .admin(admin)
                .build();

        return toResponse(farmRepository.save(farm));
    }

    public FarmResponse updateFarm(UUID id, FarmRequest request) {
        Farm farm = farmRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Farm not found"));
        farm.setName(request.getName());
        if (request.getLocation() != null) {
            farm.setLocation(request.getLocation());
        }
        return toResponse(farmRepository.save(farm));
    }

    public void deleteFarm(UUID id) {
        Farm farm = farmRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Farm not found"));
        farmRepository.delete(farm);
    }

    public Farm getFarmEntity(UUID id) {
        return farmRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Farm not found"));
    }

    private FarmResponse toResponse(Farm farm) {
        FarmResponse response = new FarmResponse();
        response.setId(farm.getId());
        response.setName(farm.getName());
        response.setLocation(farm.getLocation());
        response.setAdminEmail(farm.getAdmin().getEmail());
        response.setCreatedAt(farm.getCreatedAt());
        return response;
    }
}
