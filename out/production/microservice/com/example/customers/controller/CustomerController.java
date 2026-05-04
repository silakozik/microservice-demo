package com.example.customers.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class CustomerController {

    @GetMapping
    public String getCustomer() {
        return "OK BE CALM";
    }
}

