package com.iymen.reliable_webhook_delivery_service.persistence;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.iymen.reliable_webhook_delivery_service.model.Delivery;
import com.iymen.reliable_webhook_delivery_service.model.DeliveryState;
import com.iymen.reliable_webhook_delivery_service.model.DeliveryToSave;

import jakarta.transaction.Transactional;

@Repository
public class JpaDeliveryPersistence implements DeliveryPersistence {

    private final DeliveryJpaRepository deliveryJpaRepository;

    public JpaDeliveryPersistence(DeliveryJpaRepository deliveryJpaRepository) {
        this.deliveryJpaRepository = deliveryJpaRepository;
    }

    @Override
    public Long save(DeliveryToSave delivery) {

        DeliveryEntity entity = new DeliveryEntity(delivery.destinationUrl(),
                delivery.body(), delivery.headers(), delivery.state());
        DeliveryEntity savedEntity = deliveryJpaRepository.save(entity);
        return savedEntity.getId();
    }

    @Override
    public List<Delivery> findPendingDeliveries() {
        List<DeliveryEntity> pendingDeliveries = deliveryJpaRepository.findByState(DeliveryState.PENDING);
        List<Delivery> deliveries = new ArrayList<>();

        for (DeliveryEntity deliveryEntity : pendingDeliveries) {

            deliveries.add(new Delivery(deliveryEntity.getId(),
                    deliveryEntity.getDestinationUrl(),
                    deliveryEntity.getBody(),
                    deliveryEntity.getHeaders(),
                    deliveryEntity.getState()));

        }
        return deliveries;
    }

    @Override
    @Transactional
    public void updateState(Long id, DeliveryState state) {
        DeliveryEntity entity = deliveryJpaRepository.findById(id)
                .orElseThrow();
        entity.setState(state);

    }

}
