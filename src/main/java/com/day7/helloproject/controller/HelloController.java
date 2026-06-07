package com.day7.helloproject.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Spring Boot!";
    }

    @GetMapping("/hello/greet/{name}")
    public String sayHelloAndGreet(@PathVariable String name) {
        return "Hello from Spring Boot!\nHello, " + name + "! Welcome to Spring Boot.";
    }
    
}
