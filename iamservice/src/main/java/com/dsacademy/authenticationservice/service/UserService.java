package com.dsacademy.authenticationservice.service;

import com.dsacademy.authenticationservice.dto.requestdto.RegistryRequestDto;
import com.dsacademy.authenticationservice.dto.requestdto.UpdateUserRequestDto;
import com.dsacademy.authenticationservice.dto.responsedto.LoginResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.TokenResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserUpdateResponseDto;

/**
 * Сервис для управления пользователями и работы с Keycloak.
 *
 * @author Pochoev M.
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
     * Обновляет access token по refresh token.
     *
     * @param refreshToken refresh token пользователя
     * @return DTO с новым access и refresh токенами
     */
    TokenResponseDto refreshAccessToken(String refreshToken);


    /**
     * Выполняет аутентификацию пользователя по логину и паролю.
     *
     * @param username имя пользователя
     * @param password пароль пользователя
     * @return DTO с access и refresh токенами и временем их жизни
     */
    LoginResponseDto loginWithPassword(String username, String password);

}
