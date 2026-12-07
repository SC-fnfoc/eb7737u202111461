package com.electromove.platform.eb7737u202111461.charging.interfaces.rest;

import com.electromove.platform.eb7737u202111461.charging.domain.services.ChargingSessionCommandService;
import com.electromove.platform.eb7737u202111461.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.platform.eb7737u202111461.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.platform.eb7737u202111461.charging.interfaces.rest.transform.ChargingSessionResourceFromEntityAssembler;
import com.electromove.platform.eb7737u202111461.charging.interfaces.rest.transform.CreateChargingSessionCommandFromResourceAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/charging-sessions", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Charging Sessions", description = "Charging Session Management Endpoints")
@RequiredArgsConstructor
public class ChargingSessionsController {
    private final ChargingSessionCommandService sessionCommandService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Create a charging session", description = "Registers a new charging session and reserves energy on the station.")
    public ResponseEntity<ChargingSessionResource> createChargingSession(@RequestBody CreateChargingSessionResource resource) {
        var command = CreateChargingSessionCommandFromResourceAssembler.toCommandFromResource(resource);
        var session = sessionCommandService.handle(command);
        var sessionResource = ChargingSessionResourceFromEntityAssembler.toResourceFromEntity(session);
        return ResponseEntity.status(HttpStatus.CREATED).body(sessionResource);
    }
}
