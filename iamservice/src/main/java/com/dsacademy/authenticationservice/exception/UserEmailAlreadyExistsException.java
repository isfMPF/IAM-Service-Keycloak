package com.dsacademy.authenticationservice.exception;

import lombok.NoArgsConstructor;

/**
 * Исключение, выбрасываемое при попытке создания пользователя с уже существующим email.
 */
@NoArgsConstructor
public class UserEmailAlreadyExistsException extends RuntimeException {

    /**
     * Создаёт исключение с сообщением.
     *
     * @param message описание ошибки
     */
    public UserEmailAlreadyExistsException(String message) {
        super(message);
    }
}
