package com.dsacademy.authenticationservice.exception;

import lombok.NoArgsConstructor;

/**
 * Исключение, выбрасываемое при несанкционированном доступе.
 */
@NoArgsConstructor
public class UnauthorizedException extends RuntimeException {

    /**
     * Создаёт исключение с сообщением.
     *
     * @param message описание ошибки
     */
    public UnauthorizedException(String message) {
        super(message);
    }
}
