package com.electromove.platform.eb7737u202111461.charging.application.internal.queryservices;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingStation;
import com.electromove.platform.eb7737u202111461.charging.domain.model.queries.GetAllChargingStationsQuery;
import com.electromove.platform.eb7737u202111461.charging.domain.repositories.ChargingStationRepository;
import com.electromove.platform.eb7737u202111461.charging.domain.services.ChargingStationQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChargingStationQueryServiceImpl implements ChargingStationQueryService {
    private final ChargingStationRepository stationRepository;

    @Override
    public List<ChargingStation> handle(GetAllChargingStationsQuery query) {
        return stationRepository.findAll();
    }
}
