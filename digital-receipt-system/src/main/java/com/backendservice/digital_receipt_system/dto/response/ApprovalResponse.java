package com.backendservice.digital_receipt_system.dto.response;

public class ApprovalResponse {

    private String status;

    public ApprovalResponse(String status) {
        this.status = status;
    }

    public String getStatus() { return status; }
}
