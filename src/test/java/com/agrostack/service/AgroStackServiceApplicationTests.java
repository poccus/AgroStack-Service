package com.agrostack.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@Import(com.agrostack.service.config.TestConfig.class)
class AgroStackServiceApplicationTests {

    @Test
    void contextLoads() {
    }
}
