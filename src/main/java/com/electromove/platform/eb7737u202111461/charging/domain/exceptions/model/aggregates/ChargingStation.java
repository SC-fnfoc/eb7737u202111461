package com.electromove.platform.eb7737u202111461.charging.domain.exceptions.model.aggregates;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter 
@AllArgsConstructor 
public class ChargingStation {
    private Long id;
    private String stationCode;
    private String locationCode;
    private Energy availableEnergy;
    private Long activeSessionId;
    private Long version; // Para conservar @Version sin importar JPA

    public StationStatus getStationStatus() {
        return (availableEnergy.amount().compareTo(BigDecimal.ZERO) > 0 && activeSessionId == null)
                ? StationStatus.AVAILABLE : StationStatus.UNAVAILABLE;
    }

    public boolean isEligibleForCharging() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    public void assignSession(Long sessionId, Energy requestedEnergy) {
        if (!isEligibleForCharging()) throw new IllegalStateException("STATION_UNAVAILABLE");
        this.availableEnergy = this.availableEnergy.subtract(requestedEnergy);
        this.activeSessionId = sessionId;
    }
}