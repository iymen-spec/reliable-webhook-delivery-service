package com.iymen.reliable_webhook_delivery_service.persistence;

import java.util.List;

import com.iymen.reliable_webhook_delivery_service.model.Delivery;
import com.iymen.reliable_webhook_delivery_service.model.DeliveryState;
import com.iymen.reliable_webhook_delivery_service.model.DeliveryToSave;

public interface DeliveryPersistence {
    Long save(DeliveryToSave delivery);
    List<Delivery> findPendingDeliveries();
    void updateState(Long id, DeliveryState state);
}