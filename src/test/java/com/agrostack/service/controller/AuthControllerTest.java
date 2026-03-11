package com.agrostack.service.controller;

import com.agrostack.service.config.TestConfig;
import com.agrostack.service.dto.LoginRequest;
import com.agrostack.service.dto.RegisterRancherRequest;
import com.agrostack.service.entity.User;
import com.agrostack.service.enums.Role;
import com.agrostack.service.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@Import(com.agrostack.service.config.TestConfig.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private static final String TEST_EMAIL = "admin@agrostack.com";
    private static final String TEST_PASSWORD = "password123";
    private static final String RANCHER_EMAIL = "rancher@agrostack.com";

    @BeforeEach
    void setUp() {
        // Create admin user
        if (!userRepository.existsByEmail(TEST_EMAIL)) {
            User admin = User.builder()
                    .name("Admin User")
                    .email(TEST_EMAIL)
                    .password(passwordEncoder.encode(TEST_PASSWORD))
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(admin);
        }

        // Create rancher user
        if (!userRepository.existsByEmail(RANCHER_EMAIL)) {
            User rancher = User.builder()
                    .name("Rancher User")
                    .email(RANCHER_EMAIL)
                    .password(passwordEncoder.encode(TEST_PASSWORD))
                    .role(Role.RANCHER)
                    .build();
            userRepository.save(rancher);
        }
    }

    @Test
    void testLoginSuccess() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setEmail(TEST_EMAIL);
        request.setPassword(TEST_PASSWORD);

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty());
    }

    @Test
    void testLoginWrongPassword() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setEmail(TEST_EMAIL);
        request.setPassword("wrongpassword");

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testRegisterRancherAsAdmin() throws Exception {
        RegisterRancherRequest request = new RegisterRancherRequest();
        request.setName("New Rancher");
        request.setEmail("newrancher@agrostack.com");

        mockMvc.perform(post("/api/auth/register")
                        .with(user(TEST_EMAIL).roles("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }

    @Test
    void testRegisterRancherAsRancher() throws Exception {
        RegisterRancherRequest request = new RegisterRancherRequest();
        request.setName("Another Rancher");
        request.setEmail("anotherrancher@agrostack.com");

        mockMvc.perform(post("/api/auth/register")
                        .with(user(RANCHER_EMAIL).roles("RANCHER"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isForbidden());
    }
}
