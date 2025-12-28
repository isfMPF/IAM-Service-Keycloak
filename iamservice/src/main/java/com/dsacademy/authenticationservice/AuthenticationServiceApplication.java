package com.dsacademy.authenticationservice;

import com.dsacademy.authenticationservice.config.KeycloakProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Класс для запуска приложения.
 */
@SpringBootApplication
@EnableConfigurationProperties(KeycloakProperties.class)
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
