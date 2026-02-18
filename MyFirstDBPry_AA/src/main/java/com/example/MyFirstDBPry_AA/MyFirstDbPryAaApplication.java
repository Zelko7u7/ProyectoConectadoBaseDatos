package com.example.MyFirstDBPry_AA;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class MyFirstDbPryAaApplication {

    @GetMapping("/")
    public String home() {
        return "Hello World! Spring Boot está aquí.  Andres Aguirre N";
    }

    public static void main(String[] args) {
        SpringApplication.run(MyFirstDbPryAaApplication.class, args);
    }
}
