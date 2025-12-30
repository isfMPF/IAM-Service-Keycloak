package com.dsacademy.authenticationservice.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Преобразует роли из JWT-токена Keycloak
 * в список прав доступа Spring Security.
 *
 * @author Pochoev M.
 */
public class KeycloakJwtAuthenticationConverter implements Converter<Jwt, Collection<GrantedAuthority>> {


    /**
     * Извлекает роли из claim "roles" и
     * преобразует их в {@link GrantedAuthority}.
     *
     * @param jwt JWT-токен аутентифицированного пользователя
     * @return коллекция прав доступа или пустой список, если роли отсутствуют
     */
    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        List<String> roles = jwt.getClaimAsStringList("roles");

        if (roles == null) {
            return Collections.emptyList();
        }

        return roles.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }
}
