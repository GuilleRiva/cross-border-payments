package org.proyecto.cbp.shared.domain.ids;

import java.util.Objects;

public record PaymentId(String value) {
    public PaymentId {
        Objects.requireNonNull(value);
        if (value.isBlank())throw new IllegalArgumentException("PaymentId blank");
    }
}

// Repetir patrón para TransferId, TenantId, UserId, CorrelationId, TraceId.
