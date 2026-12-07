package com.electromove.platform.eb7737u202111461.charging.application.internal.eventhandlers;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingStation;
import com.electromove.platform.eb7737u202111461.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.platform.eb7737u202111461.charging.domain.repositories.ChargingStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import java.util.NoSuchElementException;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class ChargingSessionCreatedEventHandler {
    private final ChargingStationRepository stationRepository;

    @EventListener
    public void on(ChargingSessionCreatedEvent event) {
        ChargingStation station = stationRepository.findById(event.stationId())
                .orElseThrow(() -> new NoSuchElementException("STATION_NOT_FOUND"));
        if (Objects.equals(station.getActiveSessionId(), event.sessionId())) return;
        station.assignSession(event.sessionId(), event.requestedEnergy());
        stationRepository.save(station);
    }
}
