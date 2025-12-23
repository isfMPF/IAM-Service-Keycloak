package com.dsacademy.authenticationservice.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурационный класс для настройки OpenAPI/Swagger документации.
 */
@Configuration
public class SwaggerConfig {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("IAM Service API")
                        .version("1.0")
                        .description("""
                                **Авторизация в Swagger:**
                                
                                1. Откройте в браузере: http://localhost:8085/api/v1/auth/login
                                2. Залогиньтесь в Keycloak
                                3. После редиректа на /callback скопируйте **accessToken** из JSON-ответа
                                4. В Swagger нажмите "Authorize" → введите: ваш_access_token
                                
                                Теперь можно тестировать защищённые эндпоинты (например /update).
                                """)
                )
                .components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME, new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Введите токен в формате: eyJhbGciOi...")
                        )
                )
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME));
    }
}
