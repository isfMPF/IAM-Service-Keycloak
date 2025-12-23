package com.dsacademy.authenticationservice.service;

import com.dsacademy.authenticationservice.dto.requestdto.RegistryRequestDto;
import com.dsacademy.authenticationservice.dto.requestdto.UpdateUserRequestDto;
import com.dsacademy.authenticationservice.dto.responsedto.LoginResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.TokenResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserUpdateResponseDto;

/**
 * Сервис для управления пользователями и работы с Keycloak.
 */
public interface UserService {

    /**
     * Регистрирует нового пользователя.
     *
     * @param requestDto DTO с данными регистрации
     * @return DTO с информацией о пользователе
     */
    UserResponseDto registerUser(RegistryRequestDto requestDto);

    /**
     * Обновляет данные пользователя.
     *
     * @param keycloakId идентификатор пользователя в Keycloak
     * @param dto        DTO с обновлёнными данными
     * @return DTO с обновлённой информацией о пользователе
     */
    UserUpdateResponseDto updateUser(String keycloakId, UpdateUserRequestDto dto);

    /**
     * Формирует URL для авторизации через Keycloak.
     *
     * @return URL для перенаправления пользователя на Keycloak
     */
    String getKeycloakLoginUrl();

    /**
     * Обновляет access token по refresh token.
     *
     * @param refreshToken refresh token пользователя
     * @return DTO с новым access и refresh токенами
     */
    TokenResponseDto refreshAccessToken(String refreshToken);

    /**
     * Обрабатывает callback от Keycloak после авторизации.
     *
     * @param code код авторизации от Keycloak
     * @return DTO с access и refresh токенами
     */
    LoginResponseDto handleKeycloakCallback(String code);


}
