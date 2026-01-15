package com.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerRestController {

    @GetMapping("/status")
    public String status() {
        return "Kafka Consumer is Running...";
    }
}
