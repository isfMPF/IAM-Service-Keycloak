package com.dsacademy.authenticationservice.controller.interfaces;

import com.dsacademy.authenticationservice.dto.requestdto.RegistryRequestDto;
import com.dsacademy.authenticationservice.dto.requestdto.UpdateUserRequestDto;
import com.dsacademy.authenticationservice.dto.responsedto.LoginResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.TokenResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserUpdateResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.Jwt;

import java.io.IOException;
import java.util.Map;

/**
 * Интерфейс API для работы с пользователями и авторизацией через Keycloak.
 */
@Tag(name = "User API", description = "Операции для регистрации, обновления пользователей и работы с токенами")
public interface UserApiInterface {

    /**
     * Регистрация нового пользователя.
     *
     * @param dto DTO с данными регистрации
     * @return информация о зарегистрированном пользователе
     */
    @Operation(summary = "Регистрация пользователя")
    ResponseEntity<UserResponseDto> register(RegistryRequestDto dto);

    /**
     * Обновление данных пользователя.
     *
     * @param jwt JWT пользователя
     * @param dto DTO с обновлёнными данными
     * @return информация о пользователе после обновления
     */
    @Operation(summary = "Обновление данных пользователя")
    ResponseEntity<UserUpdateResponseDto> update(Jwt jwt, UpdateUserRequestDto dto);

    /**
     * Перенаправление на Keycloak для авторизации.
     *
     * @param response HTTP ответ для редиректа
     * @return {@link ResponseEntity} с HTTP статусом (редирект)
     */
    @Operation(summary = "Авторизация пользователя через Keycloak")
    ResponseEntity<Void> login(HttpServletResponse response) throws IOException;

    /**
     * Callback после авторизации на Keycloak.
     *
     * @param code код авторизации
     * @return access и refresh токены пользователя
     */
    @Operation(summary = "Callback после авторизации Keycloak")
    ResponseEntity<LoginResponseDto> callback(String code);

    /**
     * Обновление access token по refresh token из cookie.
     *
     * @param request  HTTP запрос
     * @param response HTTP ответ
     * @return новые токены
     */
    @Operation(summary = "Обновление access token по refresh token")
    ResponseEntity<TokenResponseDto> refreshToken(HttpServletRequest request, HttpServletResponse response);

    /**
     * Обновление access token по refresh token из тела запроса (тестовый метод только для Postman).
     *
     * @param body карта с refresh token
     * @return новые токены
     */
    @Operation(summary = "Тестовое обновление access token по refresh token (тестовый метод только для Postman)")
    ResponseEntity<TokenResponseDto> refreshTokenTest(Map<String, String> body);
}
