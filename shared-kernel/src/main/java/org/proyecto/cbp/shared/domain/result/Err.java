package org.proyecto.cbp.shared.domain.result;

import org.proyecto.cbp.shared.domain.error.AppError;

public record Err<T,E extends AppError> (E error) implements Result<T,E> {
}
