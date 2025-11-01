package com.example.purchase;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PurchaseTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(PurchaseTrackerApplication.class, args);
        System.out.println("✅ Purchase Tracker Application started successfully!");
    }
}
