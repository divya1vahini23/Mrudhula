package com.backendservice.digital_receipt_system.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class StoreNotFoundException extends RuntimeException {
    public StoreNotFoundException(String gstin) {
        super("Store not found for GSTIN: " + gstin);
    }
}