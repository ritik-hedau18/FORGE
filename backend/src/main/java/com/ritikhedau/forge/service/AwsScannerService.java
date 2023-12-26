package com.ritikhedau.forge.service;
import org.springframework.stereotype.Service;

@Service
public class AwsScannerService {
    public String performAction(String action) {
        return "Action '" + action + "' processed successfully in AwsScannerService.";
    }
// minor tweak: performance check updates
}