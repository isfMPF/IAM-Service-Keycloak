package com.dsacademy.authenticationservice.dto.responsedto;

import lombok.*;

/**
 * DTO для ответа с JWT-токенами и временем их жизни.
 */
@Data
@Builder
public class TokenResponseDto {
    private String accessToken;
    private String refreshToken;
    private long expiresIn;
    private long refreshExpiresIn;
}
