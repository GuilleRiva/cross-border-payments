package org.proyecto.cbp.shared.domain.events;

import java.time.Instant;

public interface DomainEvent {
    String id();
    String aggregateId();  //id del agregado origen
    Instant occurredOn();
    int version();            // para evolución del contrato
}


