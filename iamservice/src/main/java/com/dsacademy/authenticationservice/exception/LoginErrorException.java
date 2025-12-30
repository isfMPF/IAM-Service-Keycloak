package com.dsacademy.authenticationservice.exception;

import lombok.NoArgsConstructor;

/**
 * Исключение, выбрасываемое при ошибках аутентификации пользователя.
 *
 * @author Pochoev M.
 */
@NoArgsConstructor
public class LoginErrorException extends RuntimeException {

    /**
     * Создаёт исключение с сообщением.
     *
     * @param message описание ошибки
     */
    public LoginErrorException(String message) {
        super(message);
    }
}
