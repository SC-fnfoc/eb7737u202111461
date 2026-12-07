package com.electromove.platform.eb7737u202111461.charging.domain.exceptions.model.aggregates;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter 
@AllArgsConstructor 
public class ChargingSession {
    private Long id;
    private Long stationId;
    private String vehiclePlate;
    private Energy requestedEnergy;
    private SessionStatus sessionStatus;
    private LocalDateTime requestedAt;

    public static ChargingSession create(Long stationId, String vehiclePlate, Energy requestedEnergy, LocalDateTime requestedAt) {
        if (stationId == null || stationId <= 0) throw new IllegalArgumentException("Invalid stationId.");
        if (vehiclePlate == null || !vehiclePlate.matches("^[A-Z]{3}[0-9]{3}$")) throw new IllegalArgumentException("Invalid vehiclePlate.");
        if (requestedEnergy == null || requestedEnergy.amount().compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Energy must be > 0.");
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(ZoneId.of("America/Lima")))) throw new IllegalArgumentException("Invalid requestedAt.");
        return new ChargingSession(null, stationId, vehiclePlate, requestedEnergy, SessionStatus.PENDING, requestedAt);
    }
}
