package com.dsacademy.authenticationservice.service.impl;

import com.dsacademy.authenticationservice.dto.requestdto.RegistryRequestDto;
import com.dsacademy.authenticationservice.dto.requestdto.UpdateUserRequestDto;
import com.dsacademy.authenticationservice.dto.requestdto.UserRequestDto;
import com.dsacademy.authenticationservice.dto.responsedto.LoginResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.TokenResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserResponseDto;
import com.dsacademy.authenticationservice.dto.responsedto.UserUpdateResponseDto;
import com.dsacademy.authenticationservice.entity.User;
import com.dsacademy.authenticationservice.integration.CoworkingManagerClient;
import com.dsacademy.authenticationservice.integration.LearningManagerClient;
import com.dsacademy.authenticationservice.integration.TaskManagerClient;
import com.dsacademy.authenticationservice.mapper.UserMapper;
import com.dsacademy.authenticationservice.service.KeycloakUserService;
import com.dsacademy.authenticationservice.service.UserApplicationService;
import com.dsacademy.authenticationservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Реализация сервиса {@link UserApplicationService}.
 *
 * @author Pochoev M.
 */
@Service
@RequiredArgsConstructor
public class UserApplicationServiceImpl implements UserApplicationService {

    private final UserService userService;
    private final KeycloakUserService keycloakUserService;
    private final LearningManagerClient lmsClient;
    private final CoworkingManagerClient coworkingManagerClient;
    private final TaskManagerClient taskManagerClient;


    @Override
    @Transactional
    public UserResponseDto register(RegistryRequestDto dto) {

        User savedUser = userService.registerUser(dto);

        String keycloakId = keycloakUserService.createKeycloakUser(savedUser, dto.getPassword());
        savedUser.setKeycloakId(keycloakId);
        savedUser.setUpdatedAt(LocalDateTime.now());
        userService.save(savedUser);

        UserRequestDto externalDto = UserMapper.toDto(savedUser);
        lmsClient.createUser(externalDto);
        coworkingManagerClient.createUser(externalDto);
        taskManagerClient.createUser(externalDto);

        return UserMapper.toResponseDto(savedUser);
    }

    @Override
    @Transactional
    public UserUpdateResponseDto updateUser(String keycloakId, UpdateUserRequestDto dto) {

        User user = userService.updateUser(keycloakId, dto);
        keycloakUserService.updateKeycloakUser(user);
        return UserMapper.toUpdateResponseDto(user);

    }

    @Override
    public LoginResponseDto login(String username, String password) {
        return userService.loginWithPassword(username, password);
    }

    @Override
    public TokenResponseDto getNewAccessToken(String refreshToken) {
        return userService.refreshAccessToken(refreshToken);
    }
}
