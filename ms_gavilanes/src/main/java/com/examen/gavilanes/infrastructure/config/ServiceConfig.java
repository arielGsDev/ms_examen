package com.examen.gavilanes.infrastructure.config;

import com.examen.gavilanes.application.service.ApellidoService;
import com.examen.gavilanes.domain.ports.ApellidoRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {
    @Bean
    public ApellidoService apellidoService(ApellidoRepository repository) {
        return new ApellidoService(repository);
    }
}
