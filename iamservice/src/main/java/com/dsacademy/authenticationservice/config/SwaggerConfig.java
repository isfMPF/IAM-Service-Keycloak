package com.dsacademy.authenticationservice.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурация Swagger/OpenAPI для документирования REST API
 * с использованием JWT Bearer Authentication.
 *
 * @author Pochoev M.
 */
@Configuration
public class SwaggerConfig {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    /**
     * Настраивает OpenAPI/Swagger документацию для IAM Service.
     *
     * @return объект {@link OpenAPI} с конфигурацией документации и схемой безопасности
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("IAM Service API")
                        .version("1.0")
                        .description("""
                                **Аутентификация в Swagger (JWT):**
                                1. Выполните вход и получите **access token**
                                2. В Swagger нажмите кнопку **Authorize**
                                3. Введите JWT в формате:
                                   `Bearer eyJhbGciOiJIUzI1NiJ9...
                                После авторизации становятся доступны защищённые эндпоинты API.
                                """
                        )
                )
                .components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME, new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("JWT access token")
                        )
                )
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME));
    }
}
