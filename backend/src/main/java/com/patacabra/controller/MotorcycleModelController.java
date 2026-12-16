package com.patacabra.controller;

import com.patacabra.dto.MotorcycleModelRequest;
import com.patacabra.dto.MotorcycleModelResponse;
import com.patacabra.service.MotorcycleModelService;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/models")
public class MotorcycleModelController {

    private final MotorcycleModelService service;

    public MotorcycleModelController(MotorcycleModelService service) {
        this.service = service;
    }

    @GetMapping
    public Page<MotorcycleModelResponse> findAll(@ParameterObject Pageable pageable) {
        return service.findAll(pageable);
    }

    @GetMapping("/{id}")
    public MotorcycleModelResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MotorcycleModelResponse create(@Valid @RequestBody MotorcycleModelRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public MotorcycleModelResponse update(@PathVariable Long id, @Valid @RequestBody MotorcycleModelRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
