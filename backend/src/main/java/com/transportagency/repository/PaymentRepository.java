package com.transportagency.repository;

import com.transportagency.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends MongoRepository<Payment, String> {
    Optional<Payment> findByGatewayTransactionId(String gatewayTransactionId);
    List<Payment> findByBookingId(String bookingId);
    List<Payment> findByBookingNumber(String bookingNumber);
    List<Payment> findByCustomerId(String customerId);
    List<Payment> findByCustomerEmail(String customerEmail);
    List<Payment> findByGateway(String gateway);
    List<Payment> findByStatus(String status);
    List<Payment> findByGatewayAndStatus(String gateway, String status);
}