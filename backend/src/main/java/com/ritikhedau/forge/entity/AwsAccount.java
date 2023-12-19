package com.ritikhedau.forge.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "aws_accounts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AwsAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String accountName;

    @Column(nullable = false, unique = true)
    private String accountId;

    private String accessKey;

    private String secretKey;

    private Long userId;

    private String status; // CONNECTED, FAILED

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) status = "CONNECTED";
    }
// minor tweak: performance check updates
}

// minor tweak: update verification rules and configs
