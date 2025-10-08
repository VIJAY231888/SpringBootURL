package com.LogerDemo.LoggerSample;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Gold {

    private static final double price = 11300.00;


    @GetMapping("/gold/calculate")
    public String calculate(@RequestParam double weight) {
        double total = weight * price;
        return "Your gold price for " + weight + " gram is ₹ " + total;
    }
}
