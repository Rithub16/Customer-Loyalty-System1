package com.loyalty.controller;

import com.loyalty.entity.Customer;
import com.loyalty.service.CustomerService;
import com.loyalty.service.CustomerService.CustomerSummary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<?> registerCustomer(@RequestBody Customer customer) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(customerService.registerCustomer(customer));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(customerService.getCustomerById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/{id}/spend")
    public ResponseEntity<?> addPointsFromSpend(@PathVariable Long id, @RequestBody Map<String, Double> request) {
        try {
            Double amount = request.get("amount");
            if (amount == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Amount required"));
            Customer customer = customerService.addPointsFromSpend(id, amount);
            return ResponseEntity.ok(Map.of("message", "Points added!", "pointsEarned", amount, "totalPoints", customer.getTotalPoints()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/{id}/bonus")
    public ResponseEntity<?> addBonusPoints(@PathVariable Long id, @RequestBody Map<String, Double> request) {
        try {
            Double points = request.get("points");
            if (points == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Points required"));
            Customer customer = customerService.addBonusPoints(id, points);
            return ResponseEntity.ok(Map.of("message", "Bonus added!", "bonusPointsAdded", points, "totalPoints", customer.getTotalPoints()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/{id}/redeem")
    public ResponseEntity<?> redeemPoints(@PathVariable Long id, @RequestBody Map<String, Double> request) {
        try {
            Double points = request.get("points");
            if (points == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Points required"));
            Customer customer = customerService.redeemPoints(id, points);
            return ResponseEntity.ok(Map.of("message", "Points redeemed!", "pointsRedeemed", points, "remainingPoints", customer.getTotalPoints()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/{id}/summary")
    public ResponseEntity<?> getCustomerSummary(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(customerService.getCustomerSummary(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        try {
            customerService.deleteCustomer(id);
            return ResponseEntity.ok(Map.of("message", "Customer deleted"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }
}

