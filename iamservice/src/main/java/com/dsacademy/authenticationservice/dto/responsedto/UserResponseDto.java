package com.dsacademy.authenticationservice.dto.responsedto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO для ответа с данными пользователя.
 */
@Data
public class UserResponseDto {

    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String role;
    private LocalDateTime createdAt;

}
