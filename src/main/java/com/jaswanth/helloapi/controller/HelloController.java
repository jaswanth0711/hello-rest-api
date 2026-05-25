package com.jaswanth.helloapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "REST API Working!";
    }

    @GetMapping("/about")
    public String about() {
        return "My First Spring Boot API";
    }
}
