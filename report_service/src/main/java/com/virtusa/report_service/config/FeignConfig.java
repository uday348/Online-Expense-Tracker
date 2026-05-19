package com.virtusa.report_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public String feignLoggerLevel() {
        return "FULL";
    }
}