package com.dsacademy.authenticationservice.integration;

import com.dsacademy.authenticationservice.dto.requestdto.UserRequestDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Feign-клиент для взаимодействия с сервисом управления задачами.
 *
 * @author Pochoev M.
 */
@FeignClient(name = "TASK-MANAGEMENT-SYSTEM", path = "/api")
public interface TaskManagerClient {

    /**
     * Создаёт пользователя в сервисе управления задачами.
     *
     * @param dto данные пользователя
     */
    @PostMapping("/users")
    void createUser(@RequestBody @Valid UserRequestDto dto);

}
