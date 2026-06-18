package com.loyalty.service;

import com.loyalty.entity.Customer;
import com.loyalty.exception.CustomerNotFoundException;
import com.loyalty.exception.DuplicateCustomerException;
import com.loyalty.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    private static final Double POINTS_PER_RUPEE = 1.0;

    public Customer registerCustomer(Customer customer) {
        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new DuplicateCustomerException("Email already registered: " + customer.getEmail());
        }
        customer.setTotalPoints(0.0);
        customer.setRegistrationDate(LocalDateTime.now());
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
            .orElseThrow(() -> new CustomerNotFoundException("Customer not found with ID: " + id));
    }

    public Customer addPointsFromSpend(Long customerId, Double spendAmount) {
        if (spendAmount <= 0) {
            throw new IllegalArgumentException("Spend amount must be greater than 0");
        }

        Customer customer = getCustomerById(customerId);
        Double pointsEarned = spendAmount * POINTS_PER_RUPEE;
        customer.setTotalPoints(customer.getTotalPoints() + pointsEarned);
        customer.setLastUpdated(LocalDateTime.now());

        return customerRepository.save(customer);
    }

    public Customer addBonusPoints(Long customerId, Double bonusPoints) {
        if (bonusPoints <= 0) {
            throw new IllegalArgumentException("Bonus points must be greater than 0");
        }

        Customer customer = getCustomerById(customerId);
        customer.setTotalPoints(customer.getTotalPoints() + bonusPoints);
        customer.setLastUpdated(LocalDateTime.now());

        return customerRepository.save(customer);
    }

    public Customer redeemPoints(Long customerId, Double pointsToRedeem) {
        if (pointsToRedeem <= 0) {
            throw new IllegalArgumentException("Points to redeem must be greater than 0");
        }

        Customer customer = getCustomerById(customerId);

        if (customer.getTotalPoints() < pointsToRedeem) {
            throw new IllegalArgumentException("Insufficient points. Available: " + customer.getTotalPoints());
        }

        customer.setTotalPoints(customer.getTotalPoints() - pointsToRedeem);
        customer.setLastUpdated(LocalDateTime.now());

        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) {
        Customer customer = getCustomerById(id);
        customerRepository.delete(customer);
    }

    public CustomerSummary getCustomerSummary(Long customerId) {
        Customer customer = getCustomerById(customerId);
        return new CustomerSummary(customer.getId(), customer.getName(), customer.getEmail(),
                                   customer.getTotalPoints(), customer.getRegistrationDate(), customer.getLastUpdated());
    }

    public static class CustomerSummary {
        public Long id;
        public String name;
        public String email;
        public Double totalPoints;
        public LocalDateTime registrationDate;
        public LocalDateTime lastUpdated;

        public CustomerSummary(Long id, String name, String email, Double totalPoints,
                              LocalDateTime registrationDate, LocalDateTime lastUpdated) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.totalPoints = totalPoints;
            this.registrationDate = registrationDate;
            this.lastUpdated = lastUpdated;
        }
    }
}

