package com.itr;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ItrApplication {
    public static void main(String[] args) {
        SpringApplication.run(ItrApplication.class, args);
        System.out.println("🚀 ITR Recommendation System Started on http://localhost:8080");
    }
}
