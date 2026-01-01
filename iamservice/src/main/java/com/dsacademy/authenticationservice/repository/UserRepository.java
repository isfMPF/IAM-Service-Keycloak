package com.dsacademy.authenticationservice.repository;

import com.dsacademy.authenticationservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Репозиторий для работы с сущностью {@link User}.
 *
 * @author Pochoev M.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Находит пользователя по email.
     *
     * @param email email пользователя
     * @return Optional с пользователем или пустой, если не найден
     */
    Optional<User> findByEmail(String email);

    /**
     * Находит пользователя по идентификатору Keycloak.
     *
     * @param id идентификатор пользователя в Keycloak
     * @return Optional с пользователем или пустой, если не найден
     */
    Optional<User> findByKeycloakId(String id);

}
