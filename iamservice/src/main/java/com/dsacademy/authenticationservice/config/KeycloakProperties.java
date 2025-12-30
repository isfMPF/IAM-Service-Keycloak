package com.dsacademy.authenticationservice.config;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * Конфигурационные свойства для подключения к Keycloak.
 *
 * @author Pochoev M.
 */
@ConfigurationProperties(prefix = "keycloak")
@Validated
@Getter
@Setter
public class KeycloakProperties {
    @NotBlank
    private String serverUrl;

    @NotBlank
    private String realm;

    @NotBlank
    private String clientId;

    @NotBlank
    private String clientSecret;
}
