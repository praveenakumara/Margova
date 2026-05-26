package com.transportagency.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Document(collection = "payments")
public class Payment {
    @Id
    private String id;
    private String bookingId;
    private String bookingNumber;
    private String customerId;
    private String customerEmail;
    private String gateway; // PHONEPE, PAYTM, GPAY, BHIM_UPI, PAYPAL, STRIPE, CARD
    private String gatewayTransactionId;
    private String upiId;
    private double amount;
    private String currency;
    private String status; // PENDING, PROCESSING, SUCCESS, FAILED, REFUNDED
    private String description;
    private String failureReason;
    private LocalDateTime paymentDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Payment(String bookingId, String bookingNumber, String customerId, 
                   String customerEmail, String gateway, double amount) {
        this.bookingId = bookingId;
        this.bookingNumber = bookingNumber;
        this.customerId = customerId;
        this.customerEmail = customerEmail;
        this.gateway = gateway;
        this.amount = amount;
        this.currency = "INR";
        this.status = "PENDING";
        this.gatewayTransactionId = generateTransactionId(gateway);
        this.paymentDate = LocalDateTime.now();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    private String generateTransactionId(String gateway) {
        String prefix;
        switch (gateway.toUpperCase()) {
            case "PHONEPE": prefix = "PP"; break;
            case "PAYTM":   prefix = "PY"; break;
            case "GPAY":    prefix = "GP"; break;
            case "BHIM_UPI": prefix = "UP"; break;
            case "PAYPAL":  prefix = "PL"; break;
            case "STRIPE":  prefix = "ST"; break;
            default:        prefix = "TX"; break;
        }
        return prefix + System.currentTimeMillis() + String.format("%04d", (int)(Math.random() * 10000));
    }
}