package org.proyecto.cbp.shared.domain.error;

public record ValidationError(String message) implements AppError{
   @Override public String code() {return "VALIDATION";}
}
