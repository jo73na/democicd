package com.democicd.democicd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemocicdApplication {
    @GetMapping("/")
    public String home() {
        return "Spring Boot CI/CD is working!";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
    public static void main(String[] args) {
        SpringApplication.run(DemocicdApplication.class, args);
    }

}
