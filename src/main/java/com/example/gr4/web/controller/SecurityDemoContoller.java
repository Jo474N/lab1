package com.example.gr4.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityDemoContoller {
    @GetMapping("/api/public/ping")
    public String publicPing() {
        return "Public endpoint is reachable";
    }

    @GetMapping("/api/hello")
    public String hello() {
        return "Hello, authenticated user";
    }

    @GetMapping("/api/admin/report")
    public String adminReport() {
        return "Confidential admin report";
    }
}
