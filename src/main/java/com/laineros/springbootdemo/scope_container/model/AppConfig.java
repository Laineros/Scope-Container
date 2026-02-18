package com.laineros.springbootdemo.scope_container.model;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;

@Configuration
public class AppConfig {
    @Bean
    public String helloBean() {
        return "Hello from config";
    }

    @Bean
    public UUID randomUuid() {
        return UUID.randomUUID();
    }
}
