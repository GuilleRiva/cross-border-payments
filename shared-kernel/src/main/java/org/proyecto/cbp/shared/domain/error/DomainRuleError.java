package org.proyecto.cbp.shared.domain.error;

public record DomainRuleError(String message) implements AppError {
    @Override public String code(){ return "DOMAIN_RULE";}

}
