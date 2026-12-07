package com.electromove.platform.eb7737u202111461.charging.interfaces.rest.transform;

import com.electromove.platform.eb7737u202111461.charging.domain.model.commands.CreateChargingSessionCommand;
import com.electromove.platform.eb7737u202111461.charging.interfaces.rest.resources.CreateChargingSessionResource;

public class CreateChargingSessionCommandFromResourceAssembler {
    public static CreateChargingSessionCommand toCommandFromResource(CreateChargingSessionResource r) {
        return new CreateChargingSessionCommand(r.stationId(), r.vehiclePlate(), r.requestedEnergy(), r.requestedAt());
    }
}
