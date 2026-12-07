package com.electromove.platform.eb7737u202111461.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingSession;
import com.electromove.platform.eb7737u202111461.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.platform.eb7737u202111461.charging.infrastructure.persistence.jpa.entities.ChargingSessionEntity;
import com.electromove.platform.eb7737u202111461.shared.domain.model.valueobjects.Energy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChargingSessionRepositoryAdapter implements ChargingSessionRepository {
    private final JpaChargingSessionRepository jpaRepository;

    @Override
    public ChargingSession save(ChargingSession s) {
        ChargingSessionEntity e = new ChargingSessionEntity();
        e.setId(s.getId());
        e.setStationId(s.getStationId());
        e.setVehiclePlate(s.getVehiclePlate());
        e.setRequestedEnergyAmount(s.getRequestedEnergy().amount());
        e.setRequestedEnergyUnit(s.getRequestedEnergy().unit());
        e.setSessionStatus(s.getSessionStatus());
        e.setRequestedAt(s.getRequestedAt());
        ChargingSessionEntity saved = jpaRepository.save(e);
        return new ChargingSession(saved.getId(), saved.getStationId(), saved.getVehiclePlate(),
                new Energy(saved.getRequestedEnergyAmount(), saved.getRequestedEnergyUnit()),
                saved.getSessionStatus(), saved.getRequestedAt());
    }
}
