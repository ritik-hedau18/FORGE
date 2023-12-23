package com.ritikhedau.forge.repository;

import com.ritikhedau.forge.entity.OptimizationRule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OptimizationRuleRepository extends JpaRepository<OptimizationRule, Long> {
    List<OptimizationRule> findByAwsAccountId(Long awsAccountId);
}

// minor tweak: update verification rules and configs
