package org.proyecto.cbp.shared.domain.primitive;

import java.util.Objects;

public record NonEmptyString(String value) {
    public NonEmptyString {
        Objects.requireNonNull(value);
        if (value.isBlank()) throw new IllegalArgumentException("blank");
    }
}
