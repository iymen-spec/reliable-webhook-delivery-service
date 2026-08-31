package com.iymen.reliable_webhook_delivery_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.client.RestClient;

import com.iymen.reliable_webhook_delivery_service.config.RetryProperties;

@EnableScheduling
@SpringBootApplication
@EnableConfigurationProperties(RetryProperties.class)
public class ReliableWebhookDeliveryServiceApplication {

	@Bean
	RestClient.Builder restClientBuilder() {
		return RestClient.builder();
	}

	public static void main(String[] args) {
		SpringApplication.run(ReliableWebhookDeliveryServiceApplication.class, args);
	}
}