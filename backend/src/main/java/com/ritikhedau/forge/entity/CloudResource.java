package com.ritikhedau.forge.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cloud_resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CloudResource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String resourceId;

    private String resourceType; // EC2, RDS, S3, LAMBDA

    private String region;

    private String sizeType; // e.g. t3.medium, db.r5.xlarge

    private Double hourlyCost;

    private Double averageCpuUtilization; // e.g. 2.4 %

    private Double storageGb;

    private String status; // ACTIVE, IDLE, UNDERUTILIZED

    private Long awsAccountId;

    private LocalDateTime scannedAt;

    @PrePersist
    protected void onCreate() {
        scannedAt = LocalDateTime.now();
    }
}
