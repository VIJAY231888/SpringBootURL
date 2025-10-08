package com.LogerDemo.LoggerSample;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController

public class IncomTax {

    @GetMapping("/tax/calculate")
        public String calculateTax(@RequestParam double amount, @RequestParam String taxReg) {
            double tax = 0.0;

            if (taxReg.equalsIgnoreCase("old")) {
                if (amount <= 250000) tax = 0;
                else if (amount <= 500000) tax = (amount - 250000) * 0.05;
                else if (amount <= 1000000) tax = 12500 + (amount - 500000) * 0.20;
                else tax = 112500 + (amount - 1000000) * 0.30;
            }
            else if (taxReg.equalsIgnoreCase("new")) {
                if (amount <= 300000) tax = 0;
                else if (amount <= 600000) tax = (amount - 300000) * 0.05;
                else if (amount <= 900000) tax = 15000 + (amount - 600000) * 0.10;
                else tax = 150000 + (amount - 1500000) * 0.30;
            }
            else {
                return "Invalid tax regime. Please use 'old' or 'new'.";
            }

            return "For income ₹" + amount + " under " + taxReg.toUpperCase() + " regime, tax payable is ₹" + tax;
        }
    }
