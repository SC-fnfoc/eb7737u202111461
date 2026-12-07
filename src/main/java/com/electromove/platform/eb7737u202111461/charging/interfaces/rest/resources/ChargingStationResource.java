package com.electromove.platform.eb7737u202111461.charging.interfaces.rest.resources;

import com.electromove.platform.eb7737u202111461.charging.domain.model.valueobjects.StationStatus;
import com.electromove.platform.eb7737u202111461.shared.domain.model.valueobjects.Energy;

public record ChargingStationResource(
    Long id, String stationCode, String locationCode, Energy availableEnergy,
    Long activeSessionId, StationStatus stationStatus
) {}
