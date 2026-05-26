package com.transportagency.controller;

import com.transportagency.model.Customer;
import com.transportagency.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "http://localhost:3000")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable String id) {
        return customerService.getCustomerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/number/{customerNumber}")
    public ResponseEntity<Customer> getCustomerByCustomerNumber(@PathVariable String customerNumber) {
        return customerService.getCustomerByCustomerNumber(customerNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Customer> getCustomerByEmail(@PathVariable String email) {
        return customerService.getCustomerByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<Customer> getCustomerByPhone(@PathVariable String phone) {
        return customerService.getCustomerByPhone(phone)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable String id, @RequestBody Customer customer) {
        return customerService.updateCustomer(id, customer)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable String id) {
        if (customerService.deleteCustomer(id)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/type/{customerType}")
    public List<Customer> getCustomersByType(@PathVariable String customerType) {
        return customerService.getCustomersByType(customerType);
    }

    @GetMapping("/active")
    public List<Customer> getActiveCustomers() {
        return customerService.getActiveCustomers();
    }

    @GetMapping("/corporate")
    public List<Customer> getCorporateCustomers() {
        return customerService.getCorporateCustomers();
    }

    @GetMapping("/bookings/{minBookings}")
    public List<Customer> getCustomersByMinBookings(@PathVariable int minBookings) {
        return customerService.getCustomersByMinBookings(minBookings);
    }

    @GetMapping("/spent/{minAmount}")
    public List<Customer> getCustomersByMinSpent(@PathVariable double minAmount) {
        return customerService.getCustomersByMinSpent(minAmount);
    }

    @PostMapping("/{id}/bookings/increment")
    public ResponseEntity<Customer> incrementCustomerBookings(@PathVariable String id) {
        return customerService.incrementCustomerBookings(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/spending")
    public ResponseEntity<Customer> addCustomerSpending(@PathVariable String id, @RequestParam double amount) {
        return customerService.addCustomerSpending(id, amount)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/deactivate")
    public ResponseEntity<Customer> deactivateCustomer(@PathVariable String id) {
        return customerService.deactivateCustomer(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/activate")
    public ResponseEntity<Customer> activateCustomer(@PathVariable String id) {
        return customerService.activateCustomer(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}