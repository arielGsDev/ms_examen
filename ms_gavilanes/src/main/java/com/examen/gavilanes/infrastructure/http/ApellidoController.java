package com.examen.gavilanes.infrastructure.http;

import com.examen.gavilanes.application.dto.ApellidoRequest;
import com.examen.gavilanes.application.dto.ApellidoResponse;
import com.examen.gavilanes.application.service.ApellidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apellidos")
public class ApellidoController {
    private final ApellidoService service;

    public ApellidoController(ApellidoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ApellidoResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ApellidoResponse findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApellidoResponse create(@Valid @RequestBody ApellidoRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public ApellidoResponse update(@PathVariable("id") Long id, @Valid @RequestBody ApellidoRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }
}
