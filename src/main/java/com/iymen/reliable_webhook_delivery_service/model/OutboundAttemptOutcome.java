package com.iymen.reliable_webhook_delivery_service.model;

public enum OutboundAttemptOutcome {
    SUCCESS,
    RETRYABLE_FAILURE,
    NON_RETRYABLE_FAILURE
}
