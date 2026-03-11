package com.agrostack.service.service;

import com.agrostack.service.dto.UpdateProfileRequest;
import com.agrostack.service.entity.User;
import com.agrostack.service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final S3Service s3Service;

    public User getCurrentUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }

    public User updateProfile(String email, UpdateProfileRequest request) {
        User user = getCurrentUser(email);
        if (request.getName() != null) {
            user.setName(request.getName());
        }
        if (request.getProfilePictureUrl() != null) {
            user.setProfilePictureUrl(request.getProfilePictureUrl());
        }
        return userRepository.save(user);
    }

    public User uploadProfilePicture(String email, MultipartFile file) {
        User user = getCurrentUser(email);
        String url = s3Service.uploadFile(file, "profile-pictures");
        user.setProfilePictureUrl(url);
        return userRepository.save(user);
    }
}
