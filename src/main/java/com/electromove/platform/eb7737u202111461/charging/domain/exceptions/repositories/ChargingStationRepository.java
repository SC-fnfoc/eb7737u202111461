package com.electromove.platform.eb7737u202111461.charging.domain.exceptions.repositories;

Optional<ChargingStation> findById(Long id); List<ChargingStation> findAll(); ChargingStation save(ChargingStation station); long count();