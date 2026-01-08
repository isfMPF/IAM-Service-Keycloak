package com.dsacademy.authenticationservice.integration;

import com.dsacademy.authenticationservice.dto.requestdto.UserRequestDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Feign-клиент для взаимодействия с LMS-сервисом.
 *
 * @author Pochoev M.
 */
@FeignClient(name = "LMS-SERVICE", path = "/api")
public interface LearningManagerClient {

    /**
     * Создаёт пользователя в LMS-сервисе.
     *
     * @param dto данные пользователя
     */
    @PostMapping("/users")
    void createUser(@RequestBody @Valid UserRequestDto dto);
}
