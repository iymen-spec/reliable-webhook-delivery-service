package com.iymen.reliable_webhook_delivery_service.model;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public record Delivery(Long id, String destinationUrl,
          String body,
          Map<String, List<String>> headers,
          DeliveryState state,
          int attemptCount,
          Instant nextAttemptAt) {

}