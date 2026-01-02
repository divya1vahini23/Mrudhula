package com.backendservice.digital_receipt_system.helper;

import com.backendservice.digital_receipt_system.dto.BillingItemView;
import com.backendservice.digital_receipt_system.dto.BillingQueueDto;
import com.backendservice.digital_receipt_system.entities.BillingRequest;
import com.backendservice.digital_receipt_system.entities.User;
import com.backendservice.digital_receipt_system.repositories.BillingRequestItemRepository;
import com.backendservice.digital_receipt_system.repositories.UserRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BillingMapper {

    private final UserRepository userRepository;
    private final BillingRequestItemRepository billingRequestItemRepository;

    public BillingMapper(UserRepository userRepository, BillingRequestItemRepository billingRequestItemRepository) {
        this.userRepository = userRepository;
        this.billingRequestItemRepository = billingRequestItemRepository;
    }

    public BillingQueueDto queue(BillingRequest r) {
        User u = userRepository.findById(r.getCustomerId()).orElseThrow();
        List<BillingItemView> items = billingRequestItemRepository.findViewsByRequest(r.getId());

        return new BillingQueueDto(
                r.getId(),
                u.getName(),
                u.getMobileNumber(),
                r.getGrandTotal(),
                items
        );
    }
}
