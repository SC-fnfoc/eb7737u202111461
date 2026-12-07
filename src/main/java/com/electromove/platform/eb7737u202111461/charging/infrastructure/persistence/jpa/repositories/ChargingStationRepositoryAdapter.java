package com.electromove.platform.eb7737u202111461.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingStation;
import com.electromove.platform.eb7737u202111461.charging.domain.repositories.ChargingStationRepository;
import com.electromove.platform.eb7737u202111461.charging.infrastructure.persistence.jpa.entities.ChargingStationEntity;
import com.electromove.platform.eb7737u202111461.shared.domain.model.valueobjects.Energy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor 
public class ChargingStationRepositoryAdapter implements ChargingStationRepository {
    private final JpaChargingStationRepository jpaRepository;

    @Override
    public Optional<ChargingStation> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<ChargingStation> findAll() {
        return jpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public ChargingStation save(ChargingStation station) {
        ChargingStationEntity entity = new ChargingStationEntity();
        entity.setId(station.getId());
        entity.setStationCode(station.getStationCode());
        entity.setLocationCode(station.getLocationCode());
        entity.setAvailableEnergyAmount(station.getAvailableEnergy().amount());
        entity.setAvailableEnergyUnit(station.getAvailableEnergy().unit());
        entity.setActiveSessionId(station.getActiveSessionId());
        entity.setVersion(station.getVersion()); // Conserva versión original
        return toDomain(jpaRepository.saveAndFlush(entity));
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }

    private ChargingStation toDomain(ChargingStationEntity e) {
        return new ChargingStation(e.getId(), e.getStationCode(), e.getLocationCode(),
                new Energy(e.getAvailableEnergyAmount(), e.getAvailableEnergyUnit()),
                e.getActiveSessionId(), e.getVersion());
    }
}