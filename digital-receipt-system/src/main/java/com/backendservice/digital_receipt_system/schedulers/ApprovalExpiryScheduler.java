package com.backendservice.digital_receipt_system.schedulers;

import com.backendservice.digital_receipt_system.repositories.ApprovalRepository;
import jakarta.transaction.Transactional;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class ApprovalExpiryScheduler {

    private final ApprovalRepository repo;

    public ApprovalExpiryScheduler(ApprovalRepository repo) {
        this.repo = repo;
    }

    @Scheduled(fixedRate = 60000) // every 1 minute
    @Transactional
    public void expireRequests() {
        repo.expirePending(Instant.now());
    }
}
