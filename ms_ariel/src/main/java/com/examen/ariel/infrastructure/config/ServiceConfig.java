package com.examen.ariel.infrastructure.config;

import com.examen.ariel.application.service.NombreService;
import com.examen.ariel.domain.ports.NombreRepository;
import com.examen.ariel.infrastructure.client.ApellidoClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {
    @Bean
    public NombreService nombreService(NombreRepository repository, ApellidoClient apellidoClient) {
        return new NombreService(repository, apellidoClient);
    }
}
