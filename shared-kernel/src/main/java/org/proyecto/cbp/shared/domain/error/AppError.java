package org.proyecto.cbp.shared.domain.error;

public sealed interface AppError
permits ValidationError, NotFoundError, DomainRuleError{
    String code();
    String message();
}




