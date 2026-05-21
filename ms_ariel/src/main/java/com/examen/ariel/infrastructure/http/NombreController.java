package com.examen.ariel.infrastructure.http;

import com.examen.ariel.application.dto.NombreCompletoResponse;
import com.examen.ariel.application.dto.NombreRequest;
import com.examen.ariel.application.dto.NombreResponse;
import com.examen.ariel.application.service.NombreService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@RestController
@RequestMapping("/nombres")
public class NombreController {
    private final NombreService service;

    public NombreController(NombreService service) {
        this.service = service;
    }

    @GetMapping
    public List<NombreResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public NombreResponse findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NombreResponse create(@Valid @RequestBody NombreRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public NombreResponse update(@PathVariable("id") Long id, @Valid @RequestBody NombreRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }

    @GetMapping("/completo/{idNombre}/{idApellido}")
    public Mono<NombreCompletoResponse> nombreCompleto(
        @PathVariable("idNombre") Long idNombre,
        @PathVariable("idApellido") Long idApellido
    ) {
        return Mono.fromCallable(() -> service.getNombreCompleto(idNombre, idApellido))
            .subscribeOn(Schedulers.boundedElastic());
    }
}
