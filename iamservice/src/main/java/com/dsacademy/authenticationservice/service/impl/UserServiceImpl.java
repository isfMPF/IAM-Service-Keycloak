package com.dsacademy.authenticationservice.service.impl;

import com.dsacademy.authenticationservice.dto.requestdto.RegistryRequestDto;
import com.dsacademy.authenticationservice.dto.requestdto.UpdateUserRequestDto;
import com.dsacademy.authenticationservice.dto.responsedto.LoginResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.TokenResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserUpdateResponseDto;
import com.dsacademy.authenticationservice.entity.User;
import com.dsacademy.authenticationservice.exception.UnauthorizedException;
import com.dsacademy.authenticationservice.exception.UserEmailAlreadyExistsException;
import com.dsacademy.authenticationservice.exception.UserNotFoundException;
import com.dsacademy.authenticationservice.mapper.UserMapper;
import com.dsacademy.authenticationservice.repository.UserRepository;
import com.dsacademy.authenticationservice.service.KeycloakUserService;
import com.dsacademy.authenticationservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

/**
 * Реализация сервиса {@link UserService} для управления пользователями
 * и интеграции с Keycloak.
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final KeycloakUserService keycloakUserService;
    private final PasswordEncoder passwordEncoder;
    private final RestClient restClient;

    @Value("${keycloak.server-url}")
    private String serverUrl;

    @Value("${keycloak.realm}")
    private String realm;

    @Value("${keycloak.client-id}")
    private String clientId;

    @Value("${keycloak.client-secret}")
    private String clientSecret;

    private static final String REDIRECT_URI = "http://localhost:8085/api/v1/auth/callback";

    @Override
    public UserResponseDto registerUser(RegistryRequestDto requestDto) {

        userRepository.findByEmail(requestDto.getEmail()).ifPresent(u -> {
            throw new UserEmailAlreadyExistsException("Пользователь с таким email уже существует");
        });
        User user = UserMapper.toEntity(requestDto);
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        User savedUser = userRepository.save(user);
        keycloakUserService.createKeycloakUser(savedUser, requestDto.getPassword());
        return UserMapper.toResponseDto(savedUser);
    }

    @Override
    public UserUpdateResponseDto updateUser(String keycloakId, UpdateUserRequestDto dto) {
        User user = userRepository.findByKeycloakId(keycloakId)
                .orElseThrow(() -> new UserNotFoundException("Пользователь не найден"));
        if (dto.getFirstName() != null) {
            user.setFirstName(dto.getFirstName());
        }
        if (dto.getLastName() != null) {
            user.setLastName(dto.getLastName());
        }
        user.setUpdatedAt(LocalDateTime.now());
        User updatedUser = userRepository.save(user);
        keycloakUserService.updateKeycloakUser(updatedUser);
        return UserMapper.toUpdateResponseDto(updatedUser);
    }

    @Override
    public String getKeycloakLoginUrl() {
        String authorizationEndpoint = serverUrl + "/realms/" + realm + "/protocol/openid-connect/auth";

        return UriComponentsBuilder.fromUriString(authorizationEndpoint)
                .queryParam("client_id", clientId)
                .queryParam("redirect_uri", REDIRECT_URI)
                .queryParam("response_type", "code")
                .queryParam("scope", "openid profile email")
                .queryParam("state", UUID.randomUUID().toString())
                .build()
                .encode()
                .toUriString();
    }

    @Override
    public LoginResponseDto handleKeycloakCallback(String code) {
        String tokenUrl = serverUrl + "/realms/" + realm + "/protocol/openid-connect/token";

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "authorization_code");
        body.add("client_id", clientId);
        body.add("client_secret", clientSecret);
        body.add("code", code);
        body.add("redirect_uri", REDIRECT_URI);

        Map<String, Object> responseBody = callKeycloakTokenEndpoint(tokenUrl, body);

        return LoginResponseDto.builder()
                .accessToken((String) responseBody.get("access_token"))
                .refreshToken((String) responseBody.get("refresh_token"))
                .expiresIn(getLongValue(responseBody, "expires_in"))
                .build();
    }

    @Override
    public TokenResponseDto refreshAccessToken(String refreshToken) {
        String tokenUrl = serverUrl + "/realms/" + realm + "/protocol/openid-connect/token";

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "refresh_token");
        body.add("client_id", clientId);
        body.add("client_secret", clientSecret);
        body.add("refresh_token", refreshToken);

        Map<String, Object> responseBody = callKeycloakTokenEndpoint(tokenUrl, body);

        String newRefreshToken = (String) responseBody.get("refresh_token");
        if (newRefreshToken == null) {
            newRefreshToken = refreshToken;
        }

        return TokenResponseDto.builder()
                .accessToken((String) responseBody.get("access_token"))
                .refreshToken(newRefreshToken)
                .expiresIn(getLongValue(responseBody, "expires_in"))
                .refreshExpiresIn(getLongValue(responseBody, "refresh_expires_in"))
                .build();
    }

    /**
     * Вызывает Keycloak token endpoint для получения токенов.
     *
     * @param tokenUrl URL token endpoint
     * @param body     тело запроса
     * @return карта с ответом от Keycloak
     * @throws UnauthorizedException если Keycloak возвращает ошибку
     */
    private Map<String, Object> callKeycloakTokenEndpoint(String tokenUrl, MultiValueMap<String, String> body) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<Map<String, Object>> response = restClient.post()
                .uri(tokenUrl)
                .headers(h -> h.addAll(headers))
                .body(body)
                .retrieve()
                .onStatus(HttpStatusCode::isError, (request, resp) -> {
                    throw new UnauthorizedException("Ошибка авторизации в Keycloak: " + resp.getStatusCode());
                })
                .toEntity(new ParameterizedTypeReference<>() {
                });

        Map<String, Object> responseBody = response.getBody();
        if (responseBody == null) {
            throw new RuntimeException("Пустой ответ от Keycloak token endpoint");
        }

        return responseBody;
    }


    /**
     * Преобразует значение из Map в long.
     *
     * @param map карта с данными
     * @param key ключ значения
     * @return значение в long
     * @throws IllegalStateException если значение нельзя преобразовать
     */
    private long getLongValue(Map<String, Object> map, String key) {
        Object value = map.get(key);
        if (value instanceof Integer) {
            return ((Integer) value).longValue();
        }
        if (value instanceof Long) {
            return (Long) value;
        }
        throw new IllegalStateException("Не удалось преобразовать значение " + key + " в long");
    }

}
