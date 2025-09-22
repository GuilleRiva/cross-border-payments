package org.proyecto.cbp.shared.domain.pagination;

public record Page<T>(java.util.List<T> content, int page, int size, long totalElements) {
}
