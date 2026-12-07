package com.electromove.platform.eb7737u202111461.charging.interfaces.rest.resources;

import com.electromove.platform.eb7737u202111461.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.platform.eb7737u202111461.shared.domain.model.valueobjects.Energy;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public record ChargingSessionResource(
    Long id, Long stationId, String vehiclePlate, Energy requestedEnergy,
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime requestedAt,
    SessionStatus sessionStatus
) {}
