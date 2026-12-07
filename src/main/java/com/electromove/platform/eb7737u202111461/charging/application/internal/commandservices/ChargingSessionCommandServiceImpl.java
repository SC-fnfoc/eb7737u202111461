package com.electromove.platform.eb7737u202111461.charging.application.internal.commandservices;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingSession;
import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingStation;
import com.electromove.platform.eb7737u202111461.charging.domain.model.commands.CreateChargingSessionCommand;
import com.electromove.platform.eb7737u202111461.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.platform.eb7737u202111461.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.platform.eb7737u202111461.charging.domain.repositories.ChargingStationRepository;
import com.electromove.platform.eb7737u202111461.charging.domain.services.ChargingSessionCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ChargingSessionCommandServiceImpl implements ChargingSessionCommandService {
    private final ChargingSessionRepository sessionRepository;
    private final ChargingStationRepository stationRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public ChargingSession handle(CreateChargingSessionCommand cmd) {
        ChargingSession session = ChargingSession.create(cmd.stationId(), cmd.vehiclePlate(), cmd.requestedEnergy(), cmd.requestedAt());
        ChargingStation station = stationRepository.findById(cmd.stationId())
                .orElseThrow(() -> new NoSuchElementException("STATION_NOT_FOUND"));

        if (!station.isEligibleForCharging()) throw new IllegalStateException("STATION_UNAVAILABLE");
        if (!station.getAvailableEnergy().unit().equals(cmd.requestedEnergy().unit())) throw new IllegalStateException("UNIT_MISMATCH");
        if (cmd.requestedEnergy().amount().compareTo(station.getAvailableEnergy().amount()) > 0) throw new IllegalStateException("INSUFFICIENT_ENERGY");

        ChargingSession saved = sessionRepository.save(session);
        eventPublisher.publishEvent(new ChargingSessionCreatedEvent(saved.getStationId(), saved.getId(), saved.getRequestedEnergy(), saved.getRequestedAt()));
        return saved;
    }
}
