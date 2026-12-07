package com.electromove.platform.eb7737u202111461.charging.domain.model.events;

import com.electromove.platform.eb7737u202111461.shared.domain.model.valueobjects.Energy;
import java.time.LocalDateTime;

public record ChargingSessionCreatedEvent(Long stationId, Long sessionId, Energy requestedEnergy, LocalDateTime requestedAt) {}
