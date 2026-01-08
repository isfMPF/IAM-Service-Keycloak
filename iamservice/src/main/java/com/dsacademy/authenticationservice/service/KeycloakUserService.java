package com.dsacademy.authenticationservice.service;

import com.dsacademy.authenticationservice.entity.User;

/**
 * Сервис для управления пользователями в Keycloak.
 *
 * @author Pochoev M.
 */
public interface KeycloakUserService {

    /**
     * Создаёт пользователя в Keycloak.
     *
     * @param user     сущность пользователя
     * @param password пароль пользователя
     * @return ID пользователя
     */
    String createKeycloakUser(User user, String password);

    /**
     * Обновляет данные пользователя в Keycloak.
     *
     * @param user сущность пользователя
     */
    void updateKeycloakUser(User user);
}
