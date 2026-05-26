package com.transportagency.service;

import com.transportagency.model.Payment;
import com.transportagency.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    private static final Map<String, String> GATEWAY_NAMES = new LinkedHashMap<>();
    static {
        GATEWAY_NAMES.put("PHONEPE", "PhonePe");
        GATEWAY_NAMES.put("PAYTM", "Paytm");
        GATEWAY_NAMES.put("GPAY", "Google Pay");
        GATEWAY_NAMES.put("BHIM_UPI", "BHIM UPI");
        GATEWAY_NAMES.put("PAYPAL", "PayPal");
        GATEWAY_NAMES.put("STRIPE", "Stripe");
        GATEWAY_NAMES.put("CARD", "Credit/Debit Card");
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Optional<Payment> getPaymentById(String id) {
        return paymentRepository.findById(id);
    }

    public List<Payment> getPaymentsByBookingId(String bookingId) {
        return paymentRepository.findByBookingId(bookingId);
    }

    public List<Payment> getPaymentsByCustomerId(String customerId) {
        return paymentRepository.findByCustomerId(customerId);
    }

    public List<Payment> getPaymentsByStatus(String status) {
        return paymentRepository.findByStatus(status);
    }

    public Map<String, Object> initiatePayment(String bookingId, String bookingNumber, 
                                                String customerId, String customerEmail,
                                                String gateway, double amount, String upiId) {
        Payment payment = new Payment(bookingId, bookingNumber, customerId, customerEmail, gateway, amount);
        payment.setUpiId(upiId);
        payment.setDescription("Payment for booking " + bookingNumber);
        payment.setStatus("PROCESSING");
        payment = paymentRepository.save(payment);

        // Simulate gateway processing (in real app, this would call the gateway API)
        Map<String, Object> response = new HashMap<>();
        response.put("paymentId", payment.getId());
        response.put("gatewayTransactionId", payment.getGatewayTransactionId());
        response.put("gateway", gateway);
        response.put("gatewayName", GATEWAY_NAMES.getOrDefault(gateway, gateway));
        response.put("amount", payment.getAmount());
        response.put("currency", payment.getCurrency());
        response.put("status", "PROCESSING");
        response.put("upiId", upiId);
        response.put("description", payment.getDescription());

        return response;
    }

    public Map<String, Object> verifyPayment(String transactionId) {
        Optional<Payment> paymentOpt = paymentRepository.findByGatewayTransactionId(transactionId);

        if (paymentOpt.isEmpty()) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "Transaction not found");
            return error;
        }

        Payment payment = paymentOpt.get();

        // Simulate payment verification (90% success rate for demo)
        boolean success = Math.random() < 0.9;

        if (success) {
            payment.setStatus("SUCCESS");
            payment.setUpdatedAt(LocalDateTime.now());
            paymentRepository.save(payment);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("paymentId", payment.getId());
            response.put("transactionId", payment.getGatewayTransactionId());
            response.put("gateway", payment.getGateway());
            response.put("amount", payment.getAmount());
            response.put("status", "SUCCESS");
            response.put("message", "Payment verified successfully");
            return response;
        } else {
            payment.setStatus("FAILED");
            payment.setFailureReason("Transaction declined by bank");
            payment.setUpdatedAt(LocalDateTime.now());
            paymentRepository.save(payment);

            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("paymentId", payment.getId());
            response.put("transactionId", payment.getGatewayTransactionId());
            response.put("status", "FAILED");
            response.put("message", "Payment failed. Please try again.");
            return response;
        }
    }

    public Map<String, Object> refundPayment(String transactionId) {
        Optional<Payment> paymentOpt = paymentRepository.findByGatewayTransactionId(transactionId);

        if (paymentOpt.isEmpty()) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "Transaction not found");
            return error;
        }

        Payment payment = paymentOpt.get();
        if (!"SUCCESS".equals(payment.getStatus())) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "Only successful payments can be refunded");
            return error;
        }

        payment.setStatus("REFUNDED");
        payment.setUpdatedAt(LocalDateTime.now());
        paymentRepository.save(payment);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("paymentId", payment.getId());
        response.put("transactionId", payment.getGatewayTransactionId());
        response.put("amount", payment.getAmount());
        response.put("status", "REFUNDED");
        response.put("message", "Payment refunded successfully");
        return response;
    }

    public List<Map<String, Object>> getSupportedGateways() {
        List<Map<String, Object>> gateways = new ArrayList<>();
        int i = 0;
        for (Map.Entry<String, String> entry : GATEWAY_NAMES.entrySet()) {
            Map<String, Object> gw = new HashMap<>();
            gw.put("id", entry.getKey());
            gw.put("name", entry.getValue());
            gw.put("icon", getGatewayIcon(entry.getKey()));
            gw.put("popular", i < 3);
            gateways.add(gw);
            i++;
        }
        return gateways;
    }

    private String getGatewayIcon(String gateway) {
        switch (gateway) {
            case "PHONEPE":  return "📱";
            case "PAYTM":    return "🅿️";
            case "GPAY":     return "💰";
            case "BHIM_UPI": return "🏦";
            case "PAYPAL":   return "🌐";
            case "STRIPE":   return "💳";
            case "CARD":     return "💳";
            default:         return "💵";
        }
    }
}