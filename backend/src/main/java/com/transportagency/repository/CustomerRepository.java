package com.transportagency.repository;

import com.transportagency.model.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends MongoRepository<Customer, String> {
    Optional<Customer> findByCustomerNumber(String customerNumber);
    Optional<Customer> findByEmail(String email);
    Optional<Customer> findByPhone(String phone);
    List<Customer> findByCustomerType(String customerType);
    List<Customer> findByIsActive(boolean isActive);
    List<Customer> findByCompanyName(String companyName);
    List<Customer> findByTotalBookingsGreaterThan(int minBookings);
    List<Customer> findByTotalSpentGreaterThan(double minAmount);
}