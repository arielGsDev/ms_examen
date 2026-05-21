package com.examen.ariel.infrastructure.client;

import com.examen.ariel.application.dto.ApellidoClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-gavilanes")
public interface ApellidoClient {
    @GetMapping("/apellidos/{id}")
    ApellidoClientResponse findById(@PathVariable("id") Long id);
}
