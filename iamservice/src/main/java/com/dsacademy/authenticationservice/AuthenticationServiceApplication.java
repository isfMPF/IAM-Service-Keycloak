package com.dsacademy.authenticationservice;

import com.dsacademy.authenticationservice.config.KeycloakProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Класс для запуска приложения.
 */
@SpringBootApplication
@EnableConfigurationProperties(KeycloakProperties.class)
@EnableFeignClients
public class AuthenticationServiceApplication {

    /**
     * Точка входа.
     *
     * @param args аргументы.
     */
    public static void main(String[] args) {
        SpringApplication.run(AuthenticationServiceApplication.class, args);
    }
}
