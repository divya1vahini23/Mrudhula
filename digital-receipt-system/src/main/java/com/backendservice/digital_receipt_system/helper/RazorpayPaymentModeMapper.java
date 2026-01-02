package com.backendservice.digital_receipt_system.helper;

import com.backendservice.digital_receipt_system.enums.PaymentMode;


public class RazorpayPaymentModeMapper {
    public static PaymentMode map(String razorpayMethod) {
        return switch (razorpayMethod) {
            case "upi" -> PaymentMode.UPI;
            case "card" -> PaymentMode.CARD;
            case "netbanking" -> PaymentMode.NETBANKING;
            case "wallet" -> PaymentMode.WALLET;
            default -> null;
        };
    }
}
