package com.agrostack.service.controller;

import com.agrostack.service.dto.CowRequest;
import com.agrostack.service.dto.CowResponse;
import com.agrostack.service.service.CowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/farms/{farmId}/cows")
@Tag(name = "Cows", description = "Cow management per farm")
@RequiredArgsConstructor
public class CowController {

    private final CowService cowService;

    @GetMapping
    @Operation(summary = "List all cows in a farm")
    public ResponseEntity<List<CowResponse>> getCowsByFarm(@PathVariable UUID farmId) {
        return ResponseEntity.ok(cowService.getCowsByFarm(farmId));
    }

    @PostMapping
    @Operation(summary = "Add a cow to a farm")
    public ResponseEntity<CowResponse> createCow(@PathVariable UUID farmId,
                                                   @Valid @RequestBody CowRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cowService.createCow(farmId, request));
    }

    @GetMapping("/{cowId}")
    @Operation(summary = "Get a specific cow")
    public ResponseEntity<CowResponse> getCowById(@PathVariable UUID farmId, @PathVariable UUID cowId) {
        return ResponseEntity.ok(cowService.getCowById(farmId, cowId));
    }

    @PutMapping("/{cowId}")
    @Operation(summary = "Update a cow")
    public ResponseEntity<CowResponse> updateCow(@PathVariable UUID farmId,
                                                   @PathVariable UUID cowId,
                                                   @Valid @RequestBody CowRequest request) {
        return ResponseEntity.ok(cowService.updateCow(farmId, cowId, request));
    }
}
