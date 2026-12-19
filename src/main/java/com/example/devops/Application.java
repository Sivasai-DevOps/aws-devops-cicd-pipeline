package com.example.devops;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

@RestController
class HealthController {

    @GetMapping("/")
    public String home() {
        return "AWS DevOps CI/CD Pipeline Application is Running!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application Status: UP";
    }

    @GetMapping("/version")
    public String version() {
        return "Version: 1.0.0";
    }
}