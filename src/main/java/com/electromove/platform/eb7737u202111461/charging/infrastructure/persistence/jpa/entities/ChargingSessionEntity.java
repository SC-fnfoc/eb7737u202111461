package com.electromove.platform.eb7737u202111461.charging.infrastructure.persistence.jpa.entities;

import com.electromove.platform.eb7737u202111461.charging.domain.model.valueobjects.SessionStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "charging_sessions")
@EntityListeners(AuditingEntityListener.class)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor 
public class ChargingSessionEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long stationId;
    @Column(nullable = false, length = 6)
    private String vehiclePlate;
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedEnergyAmount;
    @Column(nullable = false)
    private String requestedEnergyUnit;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SessionStatus sessionStatus;
    @Column(nullable = false)
    private LocalDateTime requestedAt;
    @CreatedDate @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @LastModifiedDate @Column(nullable = false)
    private LocalDateTime updatedAt;
}