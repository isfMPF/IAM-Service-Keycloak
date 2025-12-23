package com.dsacademy.authenticationservice.controller;

import com.dsacademy.authenticationservice.controller.interfaces.UserApiInterface;
import com.dsacademy.authenticationservice.dto.requestdto.RegistryRequestDto;
import com.dsacademy.authenticationservice.dto.requestdto.UpdateUserRequestDto;
import com.dsacademy.authenticationservice.dto.responsedto.LoginResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.TokenResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserUpdateResponseDto;
import com.dsacademy.authenticationservice.exception.UnauthorizedException;
import com.dsacademy.authenticationservice.service.UserService;
import com.dsacademy.authenticationservice.util.CookieUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;

/**
 * Контроллер для работы с пользователями и авторизацией через Keycloak.
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class UserController implements UserApiInterface {

    private final UserService userService;

    @Override
    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@Valid @RequestBody RegistryRequestDto dto) {
        UserResponseDto user = userService.registerUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @Override
    @PostMapping("/update")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<UserUpdateResponseDto> update(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody UpdateUserRequestDto dto) {

        String keycloakUserId = jwt.getSubject();
        UserUpdateResponseDto updatedUser = userService.updateUser(keycloakUserId, dto);
        return ResponseEntity.ok(updatedUser);
    }

    @Override
    @GetMapping("/login")
    public ResponseEntity<Void> login(HttpServletResponse response) throws IOException {
        String keycloakUrl = userService.getKeycloakLoginUrl();
        response.sendRedirect(keycloakUrl);
        return null;
    }

    @Override
    @GetMapping("/callback")
    public ResponseEntity<LoginResponseDto> callback(@RequestParam("code") String code) {
        LoginResponseDto tokens = userService.handleKeycloakCallback(code);
        return ResponseEntity.ok(tokens);
    }

    @Override
    @PostMapping("/token/refresh")
    public ResponseEntity<TokenResponseDto> refreshToken(HttpServletRequest request, HttpServletResponse response) {

        String refreshToken = CookieUtils.getRefreshToken(request)
                .orElseThrow(() -> new UnauthorizedException("Refresh token отсутствует"));
        TokenResponseDto newTokens = userService.refreshAccessToken(refreshToken);
        CookieUtils.setRefreshTokenCookie(response, newTokens.getRefreshToken(), newTokens.getRefreshExpiresIn());
        return ResponseEntity.ok(TokenResponseDto.builder()
                .accessToken(newTokens.getAccessToken())
                .expiresIn(newTokens.getExpiresIn())
                .build());
    }

    @Override
    @PostMapping("/token/refresh/test")
    public ResponseEntity<TokenResponseDto> refreshTokenTest(@RequestBody Map<String, String> body) {
        String refreshToken = body.get("refreshToken");
        if (refreshToken == null || refreshToken.isBlank()) {
            throw new UnauthorizedException("Refresh token отсутствует");
        }

        TokenResponseDto newTokens = userService.refreshAccessToken(refreshToken);
        return ResponseEntity.ok(newTokens);
    }
}
