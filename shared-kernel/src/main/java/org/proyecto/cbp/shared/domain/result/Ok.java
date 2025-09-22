package org.proyecto.cbp.shared.domain.result;

import org.proyecto.cbp.shared.domain.error.AppError;

public record Ok<T,E extends AppError>(T value) implements Result<T,E> {}
