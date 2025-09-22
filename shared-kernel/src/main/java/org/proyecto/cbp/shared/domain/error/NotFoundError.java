package org.proyecto.cbp.shared.domain.error;

public record NotFoundError(String message) implements AppError {
   @Override public String code(){ return "NOT_FOUND";}
}
