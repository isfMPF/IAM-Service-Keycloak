package com.dsacademy.authenticationservice.dto.responsedto;

import lombok.*;

/**
 * DTO для ответа при успешной аутентификации пользователя.
 *
 * @author Pochoev M.
 */
@Data
@Builder
public class LoginResponseDto {

    private String accessToken;
    private String refreshToken;
    private Long expiresIn;
}
