package com.dsacademy.authenticationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Класс для запуска приложения.
 */
@SpringBootApplication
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
