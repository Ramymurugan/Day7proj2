package com.day7.helloproject.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {
    @GetMapping("/greet/{name}")
    public String sayGreet(@PathVariable String name) {
        return "Hello, " + name + "! Welcome to Spring Boot.";
    }

}
