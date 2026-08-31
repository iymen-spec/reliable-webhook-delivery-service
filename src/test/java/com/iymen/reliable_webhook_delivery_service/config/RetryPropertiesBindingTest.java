package com.iymen.reliable_webhook_delivery_service.config;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(RetryPropertiesBindingTest.TestConfig.class)
@TestPropertySource(locations = "classpath:application.properties")
class RetryPropertiesBindingTest {

    @Autowired
    RetryProperties retryProperties;

    @Configuration
    @EnableConfigurationProperties(RetryProperties.class)
    static class TestConfig {
    }

    @Test
    void bindsRetryProperties() {
        assertEquals(3,retryProperties.maxAttempts());
        assertEquals(Duration.ofSeconds(5),retryProperties.retryDelay());
    }
}