package com.agrostack.service.controller;

import com.agrostack.service.dto.FarmRequest;
import com.agrostack.service.dto.FarmResponse;
import com.agrostack.service.service.FarmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/farms")
@Tag(name = "Farms", description = "Farm management (Admin only)")
@RequiredArgsConstructor
public class FarmController {

    private final FarmService farmService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "List all farms")
    public ResponseEntity<List<FarmResponse>> getAllFarms() {
        return ResponseEntity.ok(farmService.getAllFarms());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create a new farm")
    public ResponseEntity<FarmResponse> createFarm(@Valid @RequestBody FarmRequest request, Principal principal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(farmService.createFarm(request, principal.getName()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get farm by ID")
    public ResponseEntity<FarmResponse> getFarmById(@PathVariable UUID id) {
        return ResponseEntity.ok(farmService.getFarmById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update a farm")
    public ResponseEntity<FarmResponse> updateFarm(@PathVariable UUID id, @Valid @RequestBody FarmRequest request) {
        return ResponseEntity.ok(farmService.updateFarm(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete a farm")
    public ResponseEntity<Void> deleteFarm(@PathVariable UUID id) {
        farmService.deleteFarm(id);
        return ResponseEntity.noContent().build();
    }
}
