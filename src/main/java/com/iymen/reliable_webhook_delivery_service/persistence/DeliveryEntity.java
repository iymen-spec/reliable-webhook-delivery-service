package com.iymen.reliable_webhook_delivery_service.persistence;

import java.util.Map;
import java.time.Instant;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.iymen.reliable_webhook_delivery_service.model.DeliveryState;

@Entity
@Table(name = "deliveries")
public class DeliveryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "destination_url", columnDefinition = "TEXT")
    private String destinationUrl;

    @Column(columnDefinition = "TEXT")
    private String body;

    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, List<String>> headers;

    @Enumerated(EnumType.STRING)
    private DeliveryState state;

    @Column(name = "attempt_count", nullable = false)
    private int attemptCount;

    @Column(name = "next_attempt_at")
    private Instant nextAttemptAt;

    protected DeliveryEntity() {
    }

    public DeliveryEntity(String destinationUrl,
            String body,
            Map<String, List<String>> headers,
            DeliveryState state) {
        this.destinationUrl = destinationUrl;
        this.body = body;
        this.headers = headers;
        this.state = state;
        this.attemptCount = 0;
        this.nextAttemptAt = null;
    }

    public Long getId() {
        return id;
    }

    public String getDestinationUrl() {
        return destinationUrl;
    }

    public String getBody() {
        return body;
    }

    public Map<String, List<String>> getHeaders() {
        return headers;
    }

    public DeliveryState getState() {
        return state;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public Instant getNextAttemptAt() {
        return nextAttemptAt;
    }

    public void setState(DeliveryState state) {
        this.state = state;
    }

    public void setAttemptCount(int attemptCount) {
        this.attemptCount = attemptCount;
    }

    public void setNextAttemptAt(Instant nextAttemptAt) {
        this.nextAttemptAt = nextAttemptAt;
    }
}