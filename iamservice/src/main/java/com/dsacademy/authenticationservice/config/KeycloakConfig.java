package com.dsacademy.authenticationservice.config;

import lombok.RequiredArgsConstructor;
import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурация клиента Keycloak для взаимодействия с Keycloak Admin API.
 *
 * @author Pochoev M.
 */
@Configuration
@RequiredArgsConstructor
public class KeycloakConfig {

    private final KeycloakProperties keycloakProps;

    /**
     * Создаёт и настраивает клиент Keycloak
     * с использованием grant type Client Credentials.
     *
     * @return экземпляр {@link Keycloak} для работы с Admin API
     */
    @Bean
    public Keycloak keycloak() {
        return KeycloakBuilder.builder()
                .serverUrl(keycloakProps.getServerUrl())
                .realm(keycloakProps.getRealm())
                .clientId(keycloakProps.getClientId())
                .clientSecret(keycloakProps.getClientSecret())
                .grantType(OAuth2Constants.CLIENT_CREDENTIALS)
                .build();
    }
}
