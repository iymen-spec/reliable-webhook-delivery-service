package com.iymen.reliable_webhook_delivery_service.dto;

import java.util.List;
import java.util.Map;

import jakarta.validation.constraints.NotBlank;

public record CreateDeliveryRequest(@NotBlank String destinationUrl,
        String body, Map<String, List<String>> headers) {

}
