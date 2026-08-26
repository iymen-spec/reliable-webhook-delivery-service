package com.iymen.reliable_webhook_delivery_service.service;

import java.util.Map;
import java.util.List;

import org.springframework.stereotype.Service;

import com.iymen.reliable_webhook_delivery_service.dto.CreateDeliveryRequest;
import com.iymen.reliable_webhook_delivery_service.model.DeliveryState;
import com.iymen.reliable_webhook_delivery_service.model.DeliveryToSave;
import com.iymen.reliable_webhook_delivery_service.persistence.DeliveryPersistence;

@Service
public class DeliveryService {


    private final DeliveryPersistence persistence;

    public DeliveryService(DeliveryPersistence persistence) {
        this.persistence = persistence;
    }

    public Long acceptDelivery(CreateDeliveryRequest request){
         DeliveryToSave delivery;

         String normalizedBody = request.body()==null? "":request.body();
         Map<String, List<String>> normalizedHeaders = request.headers() == null
             ? Map.of()
             : request.headers();


        delivery = new DeliveryToSave(request.destinationUrl(),
        normalizedBody,
        normalizedHeaders,
        DeliveryState.PENDING);



        return persistence.save(delivery);
    }
}
