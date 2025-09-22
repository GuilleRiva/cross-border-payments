package org.proyecto.cbp.shared.domain.pagination;

public record PageRequest(int page, int size, Sort sort) {
    public PageRequest {
        if (page < 0 || size <= 0) throw new IllegalArgumentException("bad page/size");
    }
}
