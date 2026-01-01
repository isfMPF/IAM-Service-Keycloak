package com.dsacademy.authenticationservice.exception;

import lombok.NoArgsConstructor;

/**
 * Исключение, выбрасываемое при ошибке создания пользователя.
 *
 * @author Pochoev M.
 */
@NoArgsConstructor
public class UserCreateErrorException extends RuntimeException {

    /**
     * Создаёт исключение с сообщением.
     *
     * @param message описание ошибки
     */
    public UserCreateErrorException(String message) {
        super(message);
    }
}
