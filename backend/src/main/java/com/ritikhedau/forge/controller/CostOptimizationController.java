package com.ritikhedau.forge.controller;

import com.ritikhedau.forge.entity.CostOptimizationRecommendation;
import com.ritikhedau.forge.repository.CostOptimizationRecommendationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cost-optimizations")
public class CostOptimizationController {
    @Autowired
    private CostOptimizationRecommendationRepository repository;

    @GetMapping
    public ResponseEntity<List<CostOptimizationRecommendation>> list() {
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<CostOptimizationRecommendation> create(@RequestBody CostOptimizationRecommendation recommendation) {
        return ResponseEntity.ok(repository.save(recommendation));
    }
}