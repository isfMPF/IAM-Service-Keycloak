package com.dsacademy.authenticationservice.integration;

import com.dsacademy.authenticationservice.dto.requestdto.UserRequestDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Feign-клиент для взаимодействия с сервисом Coworking.
 *
 * @author Pochoev M.
 */
@FeignClient(name = "COWORKING-SERVICE", path = "/api/v1/users")
public interface CoworkingManagerClient {

    /**
     * Регистрирует пользователя в сервисе Coworking.
     *
     * @param dto данные пользователя для регистрации
     */
    @PostMapping("/register")
    void createUser(@RequestBody @Valid UserRequestDto dto);

}
