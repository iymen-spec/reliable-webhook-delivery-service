package com.iymen.reliable_webhook_delivery_service.service;

import org.springframework.stereotype.Service;

import com.iymen.reliable_webhook_delivery_service.client.OutboundDeliveryClient;
import com.iymen.reliable_webhook_delivery_service.model.Delivery;
import com.iymen.reliable_webhook_delivery_service.model.DeliveryState;
import com.iymen.reliable_webhook_delivery_service.model.OutboundAttemptResult;
import com.iymen.reliable_webhook_delivery_service.persistence.DeliveryPersistence;


@Service
public class DeliveryProcessor {

    private final  DeliveryPersistence persistence;
    private final OutboundDeliveryClient outboundDeliveryClient;
    public DeliveryProcessor(DeliveryPersistence persistence,OutboundDeliveryClient outboundDeliveryClient){
        this.persistence = persistence;
        this.outboundDeliveryClient = outboundDeliveryClient;
    }

    public void process(Delivery delivery){

        persistence.updateState(delivery.id(),DeliveryState.PROCESSING);

        OutboundAttemptResult result = outboundDeliveryClient.deliver(delivery.destinationUrl(),delivery.body(),delivery.headers());

        if(result.successful()){
             persistence.updateState(delivery.id(),DeliveryState.SUCCESS);
        }else{
             persistence.updateState(delivery.id(),DeliveryState.UNSUCCESSFUL);
        }

    }
}
