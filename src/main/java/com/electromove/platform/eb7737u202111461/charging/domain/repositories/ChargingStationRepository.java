package com.electromove.platform.eb7737u202111461.charging.domain.repositories;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingStation;
import java.util.List;
import java.util.Optional;

public interface ChargingStationRepository {
    Optional<ChargingStation> findById(Long id);
    List<ChargingStation> findAll();
    ChargingStation save(ChargingStation station);
    long count();
}
