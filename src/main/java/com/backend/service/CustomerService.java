package com.backend.service;


import java.util.List;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.backend.model.Customer;
import com.backend.util.KafkaConstants;


@Service
public class CustomerService {

    @KafkaListener(topics = KafkaConstants.TOPIC, groupId = "customer-group")
    public void readCustomerData(List<Customer> customers) {

        System.out.println("========= Received Customer List =========");

        customers.forEach(c -> {
            System.out.println(c);
        });

        System.out.println("==========================================");
    }
}
