package com.electromove.platform.eb7737u202111461.charging.domain.services;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingSession;
import com.electromove.platform.eb7737u202111461.charging.domain.model.commands.CreateChargingSessionCommand;

public interface ChargingSessionCommandService {
    ChargingSession handle(CreateChargingSessionCommand command);
}
