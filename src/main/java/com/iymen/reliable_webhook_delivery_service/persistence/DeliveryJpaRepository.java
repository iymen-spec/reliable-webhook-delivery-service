package com.iymen.reliable_webhook_delivery_service.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iymen.reliable_webhook_delivery_service.model.DeliveryState;

public interface DeliveryJpaRepository extends JpaRepository<DeliveryEntity,Long>{
    List<DeliveryEntity> findByState(DeliveryState state);
}
