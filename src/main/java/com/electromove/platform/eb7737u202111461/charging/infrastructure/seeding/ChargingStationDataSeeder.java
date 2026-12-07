package com.electromove.platform.eb7737u202111461.charging.infrastructure.seeding;

import com.electromove.platform.eb7737u202111461.charging.domain.model.aggregates.ChargingStation;
import com.electromove.platform.eb7737u202111461.charging.domain.repositories.ChargingStationRepository;
import com.electromove.platform.eb7737u202111461.shared.domain.model.valueobjects.Energy;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class ChargingStationDataSeeder {
    private final ChargingStationRepository repository;

    @EventListener(ApplicationReadyEvent.class)
    public void seed() {
        if (repository.count() == 0) {
            repository.save(new ChargingStation(null, "EM-200001", "LIM01", new Energy(new BigDecimal("80.00"), "KWH"), null, null));
            repository.save(new ChargingStation(null, "EM-200002", "LIM02", new Energy(new BigDecimal("120000.00"), "WH"), null, null));
            repository.save(new ChargingStation(null, "EM-200003", "LIM03", new Energy(new BigDecimal("0.00"), "KWH"), null, null));
            repository.save(new ChargingStation(null, "EM-200004", "LIM04", new Energy(new BigDecimal("65.50"), "KWH"), null, null));
        }
    }
}
