package com.dsacademy.authenticationservice.exception;

import lombok.NoArgsConstructor;

/**
 * Исключение, выбрасываемое при попытке обращения к несуществующему пользователю.
 */
@NoArgsConstructor
public class UserNotFoundException extends RuntimeException {

    /**
     * Создаёт исключение с сообщением.
     *
     * @param message описание ошибки
     */
    public UserNotFoundException(String message) {
        super(message);
    }
}
