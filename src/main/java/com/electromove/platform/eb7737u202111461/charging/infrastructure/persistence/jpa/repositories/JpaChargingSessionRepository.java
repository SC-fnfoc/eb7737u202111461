package com.electromove.platform.eb7737u202111461.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.platform.eb7737u202111461.charging.infrastructure.persistence.jpa.entities.ChargingSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaChargingSessionRepository extends JpaRepository<ChargingSessionEntity, Long> {}
