package com.LogerDemo.LoggerSample;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class EbBill {
    @GetMapping("/eb/cal")
    public String calculateEB(@RequestParam double units) {
        double amount = 0;

        if (units <= 100) {
            amount = units * 0;
        }
        else if (units <= 200) {
            amount = (units - 100) * 2.25;
        }
        else if (units <= 400) {
            amount = (100 * 2.25) + (units - 200) * 4.50;
        }
        else if (units <= 500) {
            amount = (100 * 2.25) + (200 * 4.50) + (units - 400) * 6.00;
        }
        else {
            amount = (100 * 2.25) + (200 * 4.50) + (100 * 6.00) + (units - 500) * 8.00;
        }

        return "For " + units + " units consumed, the total EB bill is ₹" + amount;
    }
}

