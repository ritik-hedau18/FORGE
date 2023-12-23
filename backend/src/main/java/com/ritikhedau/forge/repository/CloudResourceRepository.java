package com.ritikhedau.forge.repository;

import com.ritikhedau.forge.entity.CloudResource;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CloudResourceRepository extends JpaRepository<CloudResource, Long> {
    List<CloudResource> findByAwsAccountId(Long awsAccountId);
}

// minor tweak: update verification rules and configs
