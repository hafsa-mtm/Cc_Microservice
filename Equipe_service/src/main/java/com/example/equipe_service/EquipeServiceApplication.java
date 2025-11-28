package com.example.equipe_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class EquipeServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EquipeServiceApplication.class, args);
    }

}
