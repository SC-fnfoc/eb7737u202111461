package com.electromove.platform.eb7737u202111461.charging.interfaces.rest.transform;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingSession;
import com.electromove.platform.eb7737u202111461.charging.interfaces.rest.resources.ChargingSessionResource;

public class ChargingSessionResourceFromEntityAssembler {
    public static ChargingSessionResource toResourceFromEntity(ChargingSession s) {
        return new ChargingSessionResource(s.getId(), s.getStationId(), s.getVehiclePlate(),
                s.getRequestedEnergy(), s.getRequestedAt(), s.getSessionStatus());
    }
}
