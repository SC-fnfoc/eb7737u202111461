package com.electromove.platform.eb7737u202111461.charging.domain.repositories;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingSession;

public interface ChargingSessionRepository {
    ChargingSession save(ChargingSession session);
}
