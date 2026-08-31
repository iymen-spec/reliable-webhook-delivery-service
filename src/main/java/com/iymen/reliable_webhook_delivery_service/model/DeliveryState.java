package com.iymen.reliable_webhook_delivery_service.model;

public enum DeliveryState {
    PENDING,
    PROCESSING,
    SUCCESS,
    RETRY_PENDING,
    PERMANENT_FAILURE

}
