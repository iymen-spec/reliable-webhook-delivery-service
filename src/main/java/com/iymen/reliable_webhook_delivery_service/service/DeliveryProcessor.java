package com.iymen.reliable_webhook_delivery_service.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.iymen.reliable_webhook_delivery_service.client.OutboundDeliveryClient;
import com.iymen.reliable_webhook_delivery_service.config.RetryProperties;
import com.iymen.reliable_webhook_delivery_service.model.Delivery;
import com.iymen.reliable_webhook_delivery_service.model.DeliveryState;
import com.iymen.reliable_webhook_delivery_service.model.OutboundAttemptOutcome;
import com.iymen.reliable_webhook_delivery_service.model.OutboundAttemptResult;
import com.iymen.reliable_webhook_delivery_service.persistence.DeliveryPersistence;


@Service
public class DeliveryProcessor {

    private final  DeliveryPersistence persistence;
    private final OutboundDeliveryClient outboundDeliveryClient;
    private final RetryProperties retryProperties;

    public DeliveryProcessor(DeliveryPersistence persistence,OutboundDeliveryClient outboundDeliveryClient, RetryProperties retryProperties){
        this.persistence = persistence;
        this.outboundDeliveryClient = outboundDeliveryClient;
        this.retryProperties = retryProperties;
    }

    public void process(Delivery delivery){

        int attemptCount = persistence.startAttempt(delivery.id());

        OutboundAttemptResult result = outboundDeliveryClient.deliver(delivery.destinationUrl(),delivery.body(),delivery.headers());

        if(result.outcome() == OutboundAttemptOutcome.SUCCESS){
             persistence.updateState(delivery.id(),DeliveryState.SUCCESS);
        }else if(result.outcome() == OutboundAttemptOutcome.NON_RETRYABLE_FAILURE){
            persistence.updateState(delivery.id(),DeliveryState.PERMANENT_FAILURE);
        }else{
            if(attemptCount >= retryProperties.maxAttempts()){
                    persistence.updateState(delivery.id(),DeliveryState.PERMANENT_FAILURE);
            }else{

                Instant nextAttemptAt = Instant.now().plus(retryProperties.retryDelay());
                persistence.scheduleRetry(delivery.id(), nextAttemptAt);
            }
        }

    }
}
