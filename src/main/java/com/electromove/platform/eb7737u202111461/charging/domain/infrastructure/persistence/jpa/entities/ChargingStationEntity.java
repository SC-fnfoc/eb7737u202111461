package com.electromove.platform.eb7737u202111461.charging.domain.infrastructure.persistence.jpa.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "charging_stations")
@EntityListeners (AuditingEntityListener.class)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor 
public class ChargingStationEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String stationCode;
    @Column(nullable = false)
    private String locationCode;
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal availableEnergyAmount;
    @Column(nullable = false)
    private String availableEnergyUnit;
    private Long activeSessionId;
    @Version
    private Long version; // Clave para concurrencia 409
    @CreatedDate @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @LastModifiedDate @Column(nullable = false)
    private LocalDateTime updatedAt;
}
