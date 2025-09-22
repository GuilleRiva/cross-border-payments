package org.proyecto.cbp.shared.common.time;

import java.time.Instant;

public class SystemClockProvider implements ClockProvider{
    @Override
    public Instant now() {
        return java.time.Instant.now();
    }
}
