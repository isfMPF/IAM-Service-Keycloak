package com.dsacademy.authenticationservice.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Arrays;
import java.util.Optional;

/**
 * Утилитарный класс для работы с cookie refresh токена.
 */
public class CookieUtils {

    private static final String REFRESH_TOKEN_COOKIE = "refresh_token";

    /**
     * Получает refresh токен из cookie запроса.
     *
     * @param request HTTP запрос
     * @return Optional с токеном или пустой, если cookie отсутствует
     */
    public static Optional<String> getRefreshToken(HttpServletRequest request) {
        if (request.getCookies() == null) {
            return Optional.empty();
        }
        return Arrays.stream(request.getCookies())
                .filter(c -> REFRESH_TOKEN_COOKIE.equals(c.getName()))
                .map(Cookie::getValue)
                .findFirst();
    }

    /**
     * Устанавливает cookie с refresh токеном в ответ.
     *
     * @param response      HTTP ответ
     * @param token         refresh токен
     * @param maxAgeSeconds время жизни cookie в секундах
     */
    public static void setRefreshTokenCookie(HttpServletResponse response, String token, long maxAgeSeconds) {
        Cookie cookie = new Cookie(REFRESH_TOKEN_COOKIE, token);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");
        cookie.setMaxAge((int) maxAgeSeconds);
        cookie.setAttribute("SameSite", "Strict");
        response.addCookie(cookie);
    }
}
