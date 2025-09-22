package org.proyecto.cbp.shared.domain.result;

import org.proyecto.cbp.shared.domain.error.AppError;

public final class Results {
    private Results() {}
    public static <T,E extends AppError> Result<T,E> ok(T v) { return new Ok<>(v);}
    public static <T,E extends AppError> Result<T,E> err(E e) {return new Err<>(e);}
}
