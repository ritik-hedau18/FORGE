package com.ritikhedau.forge.repository;

import com.ritikhedau.forge.entity.AwsAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AwsAccountRepository extends JpaRepository<AwsAccount, Long> {
    List<AwsAccount> findByUserId(Long userId);
}
