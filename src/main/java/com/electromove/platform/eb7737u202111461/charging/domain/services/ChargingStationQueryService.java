package com.electromove.platform.eb7737u202111461.charging.domain.services;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingStation;
import com.electromove.platform.eb7737u202111461.charging.domain.model.queries.GetAllChargingStationsQuery;
import java.util.List;

public interface ChargingStationQueryService {
    List<ChargingStation> handle(GetAllChargingStationsQuery query);
}
