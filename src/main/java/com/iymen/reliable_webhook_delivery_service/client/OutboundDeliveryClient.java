package com.iymen.reliable_webhook_delivery_service.client;

import java.util.List;
import java.util.Map;

import com.iymen.reliable_webhook_delivery_service.model.OutboundAttemptResult;

public interface OutboundDeliveryClient {
    OutboundAttemptResult deliver(String destinationUrl,
            String body, Map<String, List<String>> headers);
}
