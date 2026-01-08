package com.dsacademy.authenticationservice.service;

import com.dsacademy.authenticationservice.dto.requestdto.RegistryRequestDto;
import com.dsacademy.authenticationservice.dto.requestdto.UpdateUserRequestDto;
import com.dsacademy.authenticationservice.dto.responsedto.LoginResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.TokenResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserUpdateResponseDto;

/**
 * Сервис уровня приложения для управления пользователями и аутентификацией.
 *
 * @author Pochoev M.
 */
public interface UserApplicationService {


    /**
     * Регистрирует нового пользователя.
     *
     * @param dto данные для регистрации
     * @return информация о зарегистрированном пользователе
     */
    UserResponseDto register(RegistryRequestDto dto);


    /**
     * Обновляет данные пользователя.
     *
     * @param keycloakId идентификатор пользователя в Keycloak
     * @param dto        данные для обновления
     * @return информация о пользователе после обновления
     */
    UserUpdateResponseDto updateUser(String keycloakId, UpdateUserRequestDto dto);

    /**
     * Выполняет аутентификацию пользователя по логину и паролю.
     *
     * @param username имя пользователя
     * @param password пароль пользователя
     * @return DTO с access и refresh токенами
     */
    LoginResponseDto login(String username, String password);

    /**
     * Обновляет access token по refresh token.
     *
     * @param refreshToken refresh token
     * @return DTO с обновлёнными токенами
     */
    TokenResponseDto getNewAccessToken(String refreshToken);

}
