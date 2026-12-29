package com.example.configuration.configclient;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Value;

@Slf4j
@SpringBootApplication
public class ConfigClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConfigClientApplication.class, args);
    }

    @Bean
    ApplicationRunner applicationRunner(
            @Value("${message-from-config-server}") String message,
            @Value("${message-from-vault-server}") String mes) {

        return args -> {
            log.info("Message from Config Server: " + message);
            log.info("Message from Vault: {}", mes);
        };
    }


}