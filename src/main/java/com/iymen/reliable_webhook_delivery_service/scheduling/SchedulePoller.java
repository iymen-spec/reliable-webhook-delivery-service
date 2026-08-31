package com.iymen.reliable_webhook_delivery_service.scheduling;

import java.time.Instant;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.iymen.reliable_webhook_delivery_service.model.Delivery;
import com.iymen.reliable_webhook_delivery_service.persistence.DeliveryPersistence;
import com.iymen.reliable_webhook_delivery_service.service.DeliveryProcessor;

@Component
public class SchedulePoller {

    private final DeliveryPersistence persistence;
    private final DeliveryProcessor deliveryProcessor;

    public SchedulePoller(DeliveryPersistence persistence, DeliveryProcessor deliveryProcessor) {
        this.deliveryProcessor = deliveryProcessor;
        this.persistence = persistence;
    }

    @Scheduled(fixedDelay = 5000)
    public void fire() {
        List<Delivery> deliveries = persistence.findEligibleDeliveries(Instant.now());

        for (Delivery delivery : deliveries) {
            deliveryProcessor.process(delivery);
        }
    }

}
