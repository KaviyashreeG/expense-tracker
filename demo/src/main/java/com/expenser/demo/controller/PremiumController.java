package com.expenser.demo.controller;

import com.expenser.demo.dto.PaymentResponse;
import com.expenser.demo.entity.User;
import com.expenser.demo.repository.UserRepository;
import com.expenser.demo.service.StripeService;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/premium")
@CrossOrigin(origins = "*")
public class PremiumController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StripeService stripeService;

    @PostMapping("/create-payment-intent")
    public ResponseEntity<?> createPaymentIntent() {
        try {
            // Amount in cents (1000 INR -> 100000 cents)
            // Note: Check Stripe's documentation for currency support and smallest currency unit.
            // For INR, Stripe expects the amount in the smallest currency unit (paise).
            PaymentIntent paymentIntent = stripeService.createPaymentIntent(100000L); // 1000.00 INR
            
            PaymentResponse response = new PaymentResponse(paymentIntent.getClientSecret());
            return ResponseEntity.ok(response);
        } catch (StripeException e) {
            return ResponseEntity.status(500).body("Error creating payment intent: " + e.getMessage());
        }
    }

    @PostMapping("/upgrade/{userId}")
    public ResponseEntity<?> upgradeToPremium(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setPremium(true);
        userRepository.save(user);
        
        return ResponseEntity.ok("User upgraded to premium successfully");
    }

}
