package com.klef.fsad.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClientDemo {
    public static void main(String[] args) {
        SpringApplication.run(ClientDemo.class, args);
        System.out.println("Spring Boot Backend Server is successfully running.");
        System.out.println("API endpoints initialized on http://localhost:8080/api/customers");
    }
}
