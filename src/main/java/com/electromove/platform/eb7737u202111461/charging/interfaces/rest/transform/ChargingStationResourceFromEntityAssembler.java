package com.electromove.platform.eb7737u202111461.charging.interfaces.rest.transform;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingStation;
import com.electromove.platform.eb7737u202111461.charging.interfaces.rest.resources.ChargingStationResource;

public class ChargingStationResourceFromEntityAssembler {
    public static ChargingStationResource toResourceFromEntity(ChargingStation e) {
        return new ChargingStationResource(e.getId(), e.getStationCode(), e.getLocationCode(),
                e.getAvailableEnergy(), e.getActiveSessionId(), e.getStationStatus());
    }
}
