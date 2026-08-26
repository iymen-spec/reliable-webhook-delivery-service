package com.iymen.reliable_webhook_delivery_service.client;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import com.iymen.reliable_webhook_delivery_service.model.OutboundAttemptResult;

@Component
public class RestClientOutboundDeliveryClient implements OutboundDeliveryClient {

    private final RestClient client;

    public RestClientOutboundDeliveryClient(RestClient.Builder clientBuilder) {
        this.client = clientBuilder.build();
    }

    @Override
    public OutboundAttemptResult deliver(String destinationUrl, String body, Map<String, List<String>> headers) {
        try {
            return client.post()
                    .uri(destinationUrl)
                    .headers(httpHeaders -> headers.forEach(httpHeaders::addAll))
                    .body(body)
                    .exchange((request, response) -> {
                        if (response.getStatusCode().is2xxSuccessful()) {
                            return new OutboundAttemptResult(true);
                        }
                        return new OutboundAttemptResult(false);

                    });
        } catch (ResourceAccessException e) {
            return new OutboundAttemptResult(false);
        }

    }
}
