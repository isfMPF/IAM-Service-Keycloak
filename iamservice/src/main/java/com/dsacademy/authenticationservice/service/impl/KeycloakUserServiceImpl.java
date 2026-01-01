package com.dsacademy.authenticationservice.service.impl;

import com.dsacademy.authenticationservice.config.KeycloakProperties;
import com.dsacademy.authenticationservice.entity.User;
import com.dsacademy.authenticationservice.entity.enums.Role;
import com.dsacademy.authenticationservice.exception.UserCreateErrorException;
import com.dsacademy.authenticationservice.exception.UserNotFoundException;
import com.dsacademy.authenticationservice.repository.UserRepository;
import com.dsacademy.authenticationservice.service.KeycloakUserService;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * Реализация сервиса {@link KeycloakUserService} для управления пользователями в Keycloak.
 *
 * @author Pochoev M.
 */
@Service
@RequiredArgsConstructor
public class KeycloakUserServiceImpl implements KeycloakUserService {

    private final UserRepository userRepository;
    private final Keycloak keycloak;
    private static final Integer CREATED_CODE = 201;
    private final KeycloakProperties properties;

    @Override
    public void createKeycloakUser(User user, String password) {
        UserRepresentation userRep = getUserRepresentation(user);

        Response response = keycloak.realm(properties.getRealm()).users().create(userRep);
        if (response.getStatus() != CREATED_CODE) {
            throw new UserCreateErrorException("Ошибка создания пользователя: " + response.getStatus());
        }

        String userId = keycloak.realm(properties.getRealm())
                .users()
                .search(user.getUsername())
                .getFirst()
                .getId();

        user.setKeycloakId(userId);
        userRepository.save(user);

        setPassword(userId, password);
        clearRequiredActions(userId);
        assignRole(userId);
    }

    @Override
    public void updateKeycloakUser(User user) {

        List<UserRepresentation> users = keycloak.realm(properties.getRealm()).users().search(user.getUsername());
        if (users.isEmpty()) {
            throw new UserNotFoundException("Пользователь не найден в Keycloak");
        }
        String keycloakUserId = users.getFirst().getId();
        UserRepresentation userRep = keycloak.realm(properties.getRealm()).users().get(keycloakUserId).toRepresentation();
        userRep.setFirstName(user.getFirstName());
        userRep.setLastName(user.getLastName());
        keycloak.realm(properties.getRealm()).users().get(keycloakUserId).update(userRep);

    }

    /**
     * Назначает пользователю роль STUDENT.
     *
     * @param userId ID пользователя в Keycloak
     */
    private void assignRole(String userId) {

        RoleRepresentation studentRole = keycloak.realm(properties.getRealm())
                .roles()
                .get(String.valueOf(Role.STUDENT))
                .toRepresentation();

        keycloak.realm(properties.getRealm())
                .users()
                .get(userId)
                .roles()
                .realmLevel()
                .add(List.of(studentRole));
    }

    /**
     * Создаёт UserRepresentation на основе сущности {@link User}.
     *
     * @param user сущность пользователя
     * @return представление пользователя для Keycloak
     */
    private static UserRepresentation getUserRepresentation(User user) {
        UserRepresentation userRep = new UserRepresentation();
        userRep.setUsername(user.getUsername());
        userRep.setEmail(user.getEmail());
        userRep.setFirstName(user.getFirstName());
        userRep.setLastName(user.getLastName());
        userRep.setEnabled(true);
        userRep.setEmailVerified(true);
        return userRep;
    }

    /**
     * Устанавливает пароль пользователя в Keycloak.
     *
     * @param userId   ID пользователя в Keycloak
     * @param password новый пароль
     */
    private void setPassword(String userId, String password) {
        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(password);
        credential.setTemporary(false);

        keycloak.realm(properties.getRealm())
                .users()
                .get(userId)
                .resetPassword(credential);
    }

    /**
     * Очищает обязательные действия пользователя в Keycloak.
     *
     * @param userId ID пользователя в Keycloak
     */
    private void clearRequiredActions(String userId) {
        UserResource userResource = keycloak.realm(properties.getRealm()).users().get(userId);
        UserRepresentation user = userResource.toRepresentation();

        user.setRequiredActions(Collections.emptyList());
        userResource.update(user);
    }


}
