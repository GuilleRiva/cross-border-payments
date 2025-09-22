package org.proyecto.cbp.shared.common.ids;

public class UUIDv4Generator implements IdGenerator{
    @Override
    public String newId() {
        return java.util.UUID.randomUUID().toString();
    }
}
