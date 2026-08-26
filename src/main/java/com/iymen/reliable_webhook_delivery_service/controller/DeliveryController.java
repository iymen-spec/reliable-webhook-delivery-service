package com.iymen.reliable_webhook_delivery_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.iymen.reliable_webhook_delivery_service.dto.CreateDeliveryRequest;
import com.iymen.reliable_webhook_delivery_service.service.DeliveryService;

import jakarta.validation.Valid;

@RestController
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
     }

    @PostMapping("/api/deliveries")
    public ResponseEntity<Long> acceptDeliveries( @Valid @RequestBody CreateDeliveryRequest request){
            Long deliveryId = deliveryService.acceptDelivery(request);
            return ResponseEntity.accepted().body(deliveryId);
    }
}
