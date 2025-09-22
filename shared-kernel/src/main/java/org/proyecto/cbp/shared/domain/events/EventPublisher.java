package org.proyecto.cbp.shared.domain.events;

public interface EventPublisher {
    void publish(DomainEvent event);
    default void publishAll(java.util.Collection<? extends DomainEvent> events) {
        events.forEach(this::publish);
    }
}
