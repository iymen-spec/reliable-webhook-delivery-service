package com.iymen.reliable_webhook_delivery_service.persistence;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DeliveryJpaRepository extends JpaRepository<DeliveryEntity,Long>{

    @Query("""
        select d
        from DeliveryEntity d
        where d.state = com.iymen.reliable_webhook_delivery_service.model.DeliveryState.PENDING
           or (
                d.state = com.iymen.reliable_webhook_delivery_service.model.DeliveryState.RETRY_PENDING
                and d.nextAttemptAt <= :now
           )
        """)
    List<DeliveryEntity> findEligible(@Param("now") Instant now);
}
