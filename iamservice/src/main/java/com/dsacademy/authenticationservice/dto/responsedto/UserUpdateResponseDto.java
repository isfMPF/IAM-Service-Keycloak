package com.dsacademy.authenticationservice.dto.responsedto;

import lombok.*;

import java.time.LocalDateTime;


/**
 * DTO для ответа с обновлёнными данными пользователя.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserUpdateResponseDto {

    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
