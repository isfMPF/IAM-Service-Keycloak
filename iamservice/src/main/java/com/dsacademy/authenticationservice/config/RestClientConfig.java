package com.dsacademy.authenticationservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;


/**
 * Конфигурация клиента для выполнения HTTP-запросов.
 *
 * @author Pochoev M.
 */
@Configuration
public class RestClientConfig {


    /**
     * Создаёт стандартный {@link RestClient}.
     *
     * @return экземпляр RestClient
     */
    @Bean
    public RestClient restClient() {
        return RestClient.create();
    }
}
