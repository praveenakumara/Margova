package com.transportagency.service;

import com.transportagency.model.Customer;
import com.transportagency.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CustomerService {
    
    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(String id) {
        return customerRepository.findById(id);
    }

    public Optional<Customer> getCustomerByCustomerNumber(String customerNumber) {
        return customerRepository.findByCustomerNumber(customerNumber);
    }

    public Optional<Customer> getCustomerByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    public Optional<Customer> getCustomerByPhone(String phone) {
        return customerRepository.findByPhone(phone);
    }

    public Customer createCustomer(Customer customer) {
        customer.setCreatedAt(LocalDateTime.now());
        customer.setUpdatedAt(LocalDateTime.now());
        return customerRepository.save(customer);
    }

    public Optional<Customer> updateCustomer(String id, Customer customerDetails) {
        return customerRepository.findById(id).map(customer -> {
            customer.setFirstName(customerDetails.getFirstName());
            customer.setLastName(customerDetails.getLastName());
            customer.setEmail(customerDetails.getEmail());
            customer.setPhone(customerDetails.getPhone());
            customer.setAddress(customerDetails.getAddress());
            customer.setCity(customerDetails.getCity());
            customer.setState(customerDetails.getState());
            customer.setZipCode(customerDetails.getZipCode());
            customer.setCountry(customerDetails.getCountry());
            customer.setCustomerType(customerDetails.getCustomerType());
            customer.setCompanyName(customerDetails.getCompanyName());
            customer.setTaxId(customerDetails.getTaxId());
            customer.setNotes(customerDetails.getNotes());
            customer.setUpdatedAt(LocalDateTime.now());
            return customerRepository.save(customer);
        });
    }

    public boolean deleteCustomer(String id) {
        return customerRepository.findById(id).map(customer -> {
            customerRepository.delete(customer);
            return true;
        }).orElse(false);
    }

    public List<Customer> getCustomersByType(String customerType) {
        return customerRepository.findByCustomerType(customerType);
    }

    public List<Customer> getActiveCustomers() {
        return customerRepository.findByIsActive(true);
    }

    public List<Customer> getCorporateCustomers() {
        return customerRepository.findByCustomerType("CORPORATE");
    }

    public List<Customer> getCustomersByMinBookings(int minBookings) {
        return customerRepository.findByTotalBookingsGreaterThan(minBookings);
    }

    public List<Customer> getCustomersByMinSpent(double minAmount) {
        return customerRepository.findByTotalSpentGreaterThan(minAmount);
    }

    public Optional<Customer> incrementCustomerBookings(String customerId) {
        return customerRepository.findById(customerId).map(customer -> {
            customer.setTotalBookings(customer.getTotalBookings() + 1);
            customer.setLastBookingDate(LocalDateTime.now());
            customer.setUpdatedAt(LocalDateTime.now());
            return customerRepository.save(customer);
        });
    }

    public Optional<Customer> addCustomerSpending(String customerId, double amount) {
        return customerRepository.findById(customerId).map(customer -> {
            customer.setTotalSpent(customer.getTotalSpent() + amount);
            customer.setLastBookingDate(LocalDateTime.now());
            customer.setUpdatedAt(LocalDateTime.now());
            return customerRepository.save(customer);
        });
    }

    public Optional<Customer> deactivateCustomer(String customerId) {
        return customerRepository.findById(customerId).map(customer -> {
            customer.setActive(false);
            customer.setUpdatedAt(LocalDateTime.now());
            return customerRepository.save(customer);
        });
    }

    public Optional<Customer> activateCustomer(String customerId) {
        return customerRepository.findById(customerId).map(customer -> {
            customer.setActive(true);
            customer.setUpdatedAt(LocalDateTime.now());
            return customerRepository.save(customer);
        });
    }
}