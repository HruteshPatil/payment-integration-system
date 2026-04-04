package com.payment.stripe_payment_integration.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class TestController {
    @GetMapping("/payment/test")
    public String test() {
        return "Stripe Payment Integration Service Running";
        
        
        
    }
}
