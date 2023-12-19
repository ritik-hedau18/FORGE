package com.ritikhedau.forge.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "optimization_rules")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OptimizationRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String resourceId;

    private String recommendationType; // RIGHTSIZE, TERMINATE, CLEANUP_STORAGE

    private String details;

    private Double potentialMonthlySavings;

    private String status; // OPEN, APPLIED, DISMISSED

    private Long awsAccountId;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) status = "OPEN";
    }
}
