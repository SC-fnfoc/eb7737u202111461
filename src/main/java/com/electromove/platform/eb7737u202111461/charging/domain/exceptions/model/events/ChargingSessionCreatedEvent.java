package com.electromove.platform.eb7737u202111461.charging.domain.exceptions.model.events;

public record ChargingSessionCreatedEvent(Long stationId, Long sessionId, Energy requestedEnergy, LocalDateTime requestedAt) {}