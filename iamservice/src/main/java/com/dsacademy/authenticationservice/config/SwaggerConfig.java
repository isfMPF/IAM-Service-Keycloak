package com.dsacademy.authenticationservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурационный класс для настройки OpenAPI/Swagger документации.
 */
@Configuration
public class SwaggerConfig {

    /**
     * Создает и настраивает бин OpenAPI для документации LMS API.
     * @return настроенный экземпляр OpenAPI с базовой информацией о API
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Identity and Access Management Service")
                        .version("1.0")
                        .description("Документация API для IAM"));
    }
}
