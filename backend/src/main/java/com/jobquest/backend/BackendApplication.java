package com.jobquest.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
        System.out.println("JobQuest Backend is running on http://localhost:8080");
        System.out.println("H2 Console available at http://localhost:8080/h2-console");
    }
}