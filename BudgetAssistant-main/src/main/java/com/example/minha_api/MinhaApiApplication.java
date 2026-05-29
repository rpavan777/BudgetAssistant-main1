package com.example.minha_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MinhaApiApplication {

    public static void main(String[] args) {

        SpringApplication app =
                new SpringApplication(MinhaApiApplication.class);

        app.run(args);
    }
}