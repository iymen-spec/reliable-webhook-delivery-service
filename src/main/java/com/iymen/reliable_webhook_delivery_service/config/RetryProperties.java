package com.iymen.reliable_webhook_delivery_service.config;
import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("delivery.retry")
public record RetryProperties(int maxAttempts,
    Duration retryDelay) {

}
