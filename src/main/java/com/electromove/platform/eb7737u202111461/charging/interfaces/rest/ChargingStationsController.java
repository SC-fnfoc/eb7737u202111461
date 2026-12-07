package com.electromove.platform.eb7737u202111461.charging.interfaces.rest;

import com.electromove.platform.eb7737u202111461.charging.domain.model.queries.GetAllChargingStationsQuery;
import com.electromove.platform.eb7737u202111461.charging.domain.services.ChargingStationQueryService;
import com.electromove.platform.eb7737u202111461.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.platform.eb7737u202111461.charging.interfaces.rest.transform.ChargingStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/charging-stations", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Charging Stations", description = "Charging Station Management Endpoints")
@RequiredArgsConstructor
public class ChargingStationsController {
    private final ChargingStationQueryService stationQueryService;

    @GetMapping
    @Operation(summary = "Get all charging stations", description = "Retrieves all registered charging stations with their calculated status.")
    public ResponseEntity<List<ChargingStationResource>> getAllChargingStations() {
        var stations = stationQueryService.handle(new GetAllChargingStationsQuery());
        var resources = stations.stream()
                .map(ChargingStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
