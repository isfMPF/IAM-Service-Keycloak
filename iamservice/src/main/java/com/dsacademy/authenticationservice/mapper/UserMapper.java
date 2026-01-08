package com.dsacademy.authenticationservice.mapper;

import com.dsacademy.authenticationservice.dto.requestdto.RegistryRequestDto;
import com.dsacademy.authenticationservice.dto.requestdto.UserRequestDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserUpdateResponseDto;
import com.dsacademy.authenticationservice.entity.User;
import com.dsacademy.authenticationservice.entity.enums.Role;

import java.time.LocalDateTime;

/**
 * Маппер для преобразования между сущностью {@link User} и DTO.
 *
 * @author Pochoev M.
 */
public class UserMapper {

    /**
     * Преобразует {@link RegistryRequestDto} в сущность {@link User}.
     *
     * @param dto DTO регистрации пользователя
     * @return сущность User или null, если dto равен null
     */
    public static User toEntity(RegistryRequestDto dto) {

        if (dto == null) {
            return null;
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setRole(Role.STUDENT);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        return user;
    }

    /**
     * Преобразует сущность {@link User} в {@link UserResponseDto}.
     *
     * @param user сущность пользователя
     * @return DTO с данными пользователя или null, если user равен null
     */
    public static UserResponseDto toResponseDto(User user) {
        if (user == null) {
            return null;
        }
        UserResponseDto userResponse = new UserResponseDto();
        userResponse.setId(user.getId());
        userResponse.setUsername(user.getUsername());
        userResponse.setEmail(user.getEmail());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setRole(String.valueOf(user.getRole()));
        userResponse.setCreatedAt(user.getCreatedAt());
        return userResponse;
    }

    /**
     * Преобразует сущность {@link User} в {@link UserUpdateResponseDto}.
     *
     * @param user сущность пользователя
     * @return DTO с обновлёнными данными пользователя или null, если user равен null
     */
    public static UserUpdateResponseDto toUpdateResponseDto(User user) {
        if (user == null) {
            return null;
        }
        UserUpdateResponseDto userResponse = new UserUpdateResponseDto();
        userResponse.setId(user.getId());
        userResponse.setUsername(user.getUsername());
        userResponse.setEmail(user.getEmail());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setRole(String.valueOf(user.getRole()));
        userResponse.setCreatedAt(user.getCreatedAt());
        userResponse.setUpdatedAt(user.getUpdatedAt());
        return userResponse;
    }

    /**
     * Преобразует сущность {@link User} в {@link UserRequestDto}.
     *
     * @param user сущность пользователя
     * @return DTO пользователя.
     */
    public static UserRequestDto toDto(User user) {
        return user == null ? null : UserRequestDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .build();
    }
}
