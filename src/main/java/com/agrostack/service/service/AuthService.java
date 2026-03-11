package com.agrostack.service.service;

import com.agrostack.service.dto.LoginRequest;
import com.agrostack.service.dto.LoginResponse;
import com.agrostack.service.dto.RegisterRancherRequest;
import com.agrostack.service.entity.Farm;
import com.agrostack.service.entity.User;
import com.agrostack.service.enums.Role;
import com.agrostack.service.repository.FarmRepository;
import com.agrostack.service.repository.UserRepository;
import com.agrostack.service.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final FarmRepository farmRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        String token = jwtTokenProvider.generateToken(user.getId(), user.getEmail(), user.getRole().name());
        return new LoginResponse(token, user.getEmail(), user.getRole().name());
    }

    public User registerRancher(RegisterRancherRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        // Generate temporary password
        String tempPassword = "Temp@" + UUID.randomUUID().toString().substring(0, 8);

        Farm farm = null;
        if (request.getFarmId() != null) {
            farm = farmRepository.findById(request.getFarmId())
                    .orElseThrow(() -> new IllegalArgumentException("Farm not found"));
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(tempPassword))
                .role(Role.RANCHER)
                .farm(farm)
                .build();

        return userRepository.save(user);
    }
}
