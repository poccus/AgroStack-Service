package com.agrostack.service.controller;

import com.agrostack.service.dto.DiaryRequest;
import com.agrostack.service.dto.DiaryResponse;
import com.agrostack.service.service.DiaryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@Tag(name = "Diary", description = "Cattle diary entries")
@RequiredArgsConstructor
public class DiaryController {

    private final DiaryService diaryService;

    @PostMapping("/api/farms/{farmId}/cows/{cowId}/diary")
    @Operation(summary = "Create a diary entry for a cow")
    public ResponseEntity<DiaryResponse> createEntry(@PathVariable UUID farmId,
                                                      @PathVariable UUID cowId,
                                                      @Valid @RequestBody DiaryRequest request,
                                                      Principal principal) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(diaryService.createEntry(farmId, cowId, request, principal.getName()));
    }

    @GetMapping("/api/farms/{farmId}/cows/{cowId}/diary")
    @Operation(summary = "Get all diary entries for a cow")
    public ResponseEntity<List<DiaryResponse>> getEntries(@PathVariable UUID farmId,
                                                           @PathVariable UUID cowId) {
        return ResponseEntity.ok(diaryService.getEntriesByCow(farmId, cowId));
    }

    @PostMapping("/api/diary/{entryId}/photos")
    @Operation(summary = "Upload photos to a diary entry")
    public ResponseEntity<DiaryResponse> addPhotos(@PathVariable UUID entryId,
                                                    @RequestParam("photos") List<MultipartFile> photos) {
        return ResponseEntity.ok(diaryService.addPhotos(entryId, photos));
    }
}
