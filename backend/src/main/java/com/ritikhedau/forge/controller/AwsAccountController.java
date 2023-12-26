package com.ritikhedau.forge.controller;

import com.ritikhedau.forge.entity.AwsAccount;
import com.ritikhedau.forge.repository.AwsAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/aws-accounts")
public class AwsAccountController {
    @Autowired
    private AwsAccountRepository repository;

    @GetMapping
    public ResponseEntity<List<AwsAccount>> list() {
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<AwsAccount> create(@RequestBody AwsAccount account) {
        return ResponseEntity.ok(repository.save(account));
    }
}