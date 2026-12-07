package com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates;

import com.electromove.platform.eb7737u202111461.charging.domain.model.valueobjects.StationStatus;
import com.electromove.platform.eb7737u202111461.shared.domain.model.valueobjects.Energy;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class ChargingStation {
    private Long id;
    private String stationCode;
    private String locationCode;
    private Energy availableEnergy;
    private Long activeSessionId;
    private Long version;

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
