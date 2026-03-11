package com.agrostack.service.service;

import com.agrostack.service.dto.DiaryRequest;
import com.agrostack.service.dto.DiaryResponse;
import com.agrostack.service.entity.Cow;
import com.agrostack.service.entity.DiaryEntry;
import com.agrostack.service.entity.User;
import com.agrostack.service.repository.DiaryEntryRepository;
import com.agrostack.service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DiaryService {

    private final DiaryEntryRepository diaryEntryRepository;
    private final CowService cowService;
    private final UserRepository userRepository;
    private final S3Service s3Service;

    public DiaryResponse createEntry(UUID farmId, UUID cowId, DiaryRequest request, String userEmail) {
        Cow cow = cowService.getCowEntity(farmId, cowId);
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        DiaryEntry entry = DiaryEntry.builder()
                .cow(cow)
                .date(request.getDate())
                .weather(request.getWeather())
                .observations(request.getObservations())
                .tasksDone(request.getTasksDone())
                .photoUrls(request.getPhotoUrls() != null ? request.getPhotoUrls() : new ArrayList<>())
                .createdBy(user)
                .build();

        return toResponse(diaryEntryRepository.save(entry));
    }

    public List<DiaryResponse> getEntriesByCow(UUID farmId, UUID cowId) {
        Cow cow = cowService.getCowEntity(farmId, cowId);
        return diaryEntryRepository.findByCow(cow).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public DiaryResponse addPhotos(UUID entryId, List<MultipartFile> photos) {
        DiaryEntry entry = diaryEntryRepository.findById(entryId)
                .orElseThrow(() -> new IllegalArgumentException("Diary entry not found"));

        for (MultipartFile photo : photos) {
            String url = s3Service.uploadFile(photo, "diary-photos");
            entry.getPhotoUrls().add(url);
        }

        return toResponse(diaryEntryRepository.save(entry));
    }

    private DiaryResponse toResponse(DiaryEntry entry) {
        DiaryResponse response = new DiaryResponse();
        response.setId(entry.getId());
        response.setCowId(entry.getCow().getId());
        response.setDate(entry.getDate());
        response.setWeather(entry.getWeather());
        response.setObservations(entry.getObservations());
        response.setTasksDone(entry.getTasksDone());
        response.setPhotoUrls(entry.getPhotoUrls());
        if (entry.getCreatedBy() != null) {
            response.setCreatedByEmail(entry.getCreatedBy().getEmail());
        }
        response.setCreatedAt(entry.getCreatedAt());
        return response;
    }
}
