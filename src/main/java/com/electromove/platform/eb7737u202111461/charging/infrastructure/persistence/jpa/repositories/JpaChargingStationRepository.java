package com.electromove.platform.eb7737u202111461.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.platform.eb7737u202111461.charging.infrastructure.persistence.jpa.entities.ChargingStationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaChargingStationRepository extends JpaRepository<ChargingStationEntity, Long> {}
