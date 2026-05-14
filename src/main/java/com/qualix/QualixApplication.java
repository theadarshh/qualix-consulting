package com.qualix;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
public class QualixApplication {
    public static void main(String[] args) {
        SpringApplication.run(QualixApplication.class, args);
        System.out.println("""
            ╔══════════════════════════════════════════════════════╗
            ║   QUALIX Consulting Platform v3.0  — STARTED        ║
            ║   Admin Panel : http://localhost:8080/admin          ║
            ║   API Base    : http://localhost:8080/api/v1         ║
            ║   H2 Console  : http://localhost:8080/h2-console     ║
            ╚══════════════════════════════════════════════════════╝
            """);
    }
}
