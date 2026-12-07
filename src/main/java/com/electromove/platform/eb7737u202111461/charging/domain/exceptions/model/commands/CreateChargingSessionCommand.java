package com.electromove.platform.eb7737u202111461.charging.domain.exceptions.model.commands;

public record CreateChargingSessionCommand(Long stationId, String vehiclePlate, Energy requestedEnergy, LocalDateTime requestedAt) {}