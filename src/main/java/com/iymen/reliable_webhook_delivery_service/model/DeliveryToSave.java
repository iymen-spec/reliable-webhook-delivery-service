package com.iymen.reliable_webhook_delivery_service.model;

import java.util.List;
import java.util.Map;

public record DeliveryToSave(String destinationUrl, String body,
        Map<String, List<String>> headers, DeliveryState state) {

}
