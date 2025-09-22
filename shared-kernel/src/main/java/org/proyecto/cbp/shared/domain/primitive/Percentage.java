package org.proyecto.cbp.shared.domain.primitive;

public record Percentage(int value) {
    public Percentage{
        if (value < 0 || value > 100) throw new IllegalArgumentException("0..100");
    }
}
