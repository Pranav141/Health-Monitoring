package com.pranav.healthMonitoring.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.client.RestTemplate;
import org.springframework.context.annotation.Configuration;
@Configuration
@EnableScheduling
public class Config {
    @Bean
    public RestTemplate template(){
        return new RestTemplate();
    }
}
