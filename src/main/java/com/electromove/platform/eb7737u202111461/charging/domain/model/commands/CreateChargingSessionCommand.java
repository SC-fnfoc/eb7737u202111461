package com.electromove.platform.eb7737u202111461.charging.domain.model.commands;

import com.electromove.platform.eb7737u202111461.shared.domain.model.valueobjects.Energy;
import java.time.LocalDateTime;

public record CreateChargingSessionCommand(Long stationId, String vehiclePlate, Energy requestedEnergy, LocalDateTime requestedAt) {}
