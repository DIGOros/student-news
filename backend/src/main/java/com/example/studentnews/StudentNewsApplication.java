package com.example.studentnews;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Verified by HW10 Task 3: backend changes trigger both CI and E2E workflows
@SpringBootApplication
public class StudentNewsApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentNewsApplication.class, args);
    }
}
