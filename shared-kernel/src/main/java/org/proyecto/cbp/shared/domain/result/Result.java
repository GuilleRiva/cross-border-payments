package org.proyecto.cbp.shared.domain.result;

import org.proyecto.cbp.shared.domain.error.AppError;

public sealed interface Result <T, E extends AppError> permits Ok, Err {
    default boolean isOk() { return this instanceof Ok<T,E>;}
    default boolean isErr() {return this instanceof Err<T,E>;}
}

