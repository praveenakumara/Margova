package com.transportagency.controller;

import com.transportagency.model.Payment;
import com.transportagency.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable String id) {
        return paymentService.getPaymentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/booking/{bookingId}")
    public List<Payment> getPaymentsByBooking(@PathVariable String bookingId) {
        return paymentService.getPaymentsByBookingId(bookingId);
    }

    @GetMapping("/customer/{customerId}")
    public List<Payment> getPaymentsByCustomer(@PathVariable String customerId) {
        return paymentService.getPaymentsByCustomerId(customerId);
    }

    @GetMapping("/status/{status}")
    public List<Payment> getPaymentsByStatus(@PathVariable String status) {
        return paymentService.getPaymentsByStatus(status);
    }

    @GetMapping("/gateways")
    public List<Map<String, Object>> getSupportedGateways() {
        return paymentService.getSupportedGateways();
    }

    @PostMapping("/initiate")
    public ResponseEntity<Map<String, Object>> initiatePayment(@RequestBody Map<String, Object> request) {
        try {
            String bookingId = (String) request.get("bookingId");
            String bookingNumber = (String) request.get("bookingNumber");
            String customerId = (String) request.get("customerId");
            String customerEmail = (String) request.get("customerEmail");
            String gateway = (String) request.get("gateway");
            double amount = Double.parseDouble(request.get("amount").toString());
            String upiId = (String) request.getOrDefault("upiId", "");

            Map<String, Object> result = paymentService.initiatePayment(
                bookingId, bookingNumber, customerId, customerEmail, gateway, amount, upiId
            );

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false, "message", "Payment initiation failed: " + e.getMessage()
            ));
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<Map<String, Object>> verifyPayment(@RequestBody Map<String, String> request) {
        try {
            String transactionId = request.get("transactionId");
            Map<String, Object> result = paymentService.verifyPayment(transactionId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false, "message", "Payment verification failed: " + e.getMessage()
            ));
        }
    }

    @PostMapping("/refund")
    public ResponseEntity<Map<String, Object>> refundPayment(@RequestBody Map<String, String> request) {
        try {
            String transactionId = request.get("transactionId");
            Map<String, Object> result = paymentService.refundPayment(transactionId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false, "message", "Refund failed: " + e.getMessage()
            ));
        }
    }
}