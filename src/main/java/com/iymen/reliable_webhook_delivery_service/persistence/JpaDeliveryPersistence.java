package com.iymen.reliable_webhook_delivery_service.persistence;

import java.time.Instant;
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
    public List<Delivery> findEligibleDeliveries(Instant now) {
        List<DeliveryEntity> eligibleDeliveries = deliveryJpaRepository.findEligible(now);
        List<Delivery> deliveries = new ArrayList<>();

        for (DeliveryEntity deliveryEntity : eligibleDeliveries) {

            deliveries.add(new Delivery(deliveryEntity.getId(),
                    deliveryEntity.getDestinationUrl(),
                    deliveryEntity.getBody(),
                    deliveryEntity.getHeaders(),
                    deliveryEntity.getState(),
                    deliveryEntity.getAttemptCount(),
                    deliveryEntity.getNextAttemptAt()));
        }
        return deliveries;
    }

    @Override
    @Transactional
    public void updateState(Long id,DeliveryState state){
        DeliveryEntity entity = deliveryJpaRepository.findById(id)
                .orElseThrow();

        entity.setState(state);
    }

    @Override
    @Transactional
    public int startAttempt(Long id) {
        DeliveryEntity entity = deliveryJpaRepository.findById(id)
                .orElseThrow();

        entity.setState(DeliveryState.PROCESSING);

        int attemptCount = entity.getAttemptCount()+1;
        entity.setAttemptCount(attemptCount);
        entity.setNextAttemptAt(null);
        return attemptCount;
    }

    @Override
    @Transactional
    public void scheduleRetry(Long id, Instant nextAttemptAt){
        DeliveryEntity entity = deliveryJpaRepository.findById(id)
                .orElseThrow();
        entity.setState(DeliveryState.RETRY_PENDING);
        entity.setNextAttemptAt(nextAttemptAt);
    }

}
