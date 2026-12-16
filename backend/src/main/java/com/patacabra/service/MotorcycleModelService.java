package com.patacabra.service;

import com.patacabra.dto.MotorcycleModelRequest;
import com.patacabra.dto.MotorcycleModelResponse;
import com.patacabra.exception.ConflictException;
import com.patacabra.exception.ResourceNotFoundException;
import com.patacabra.mapper.MotorcycleModelMapper;
import com.patacabra.model.MotorcycleModel;
import com.patacabra.repository.MotorcycleModelRepository;
import com.patacabra.repository.MotorcycleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MotorcycleModelService {

    private final MotorcycleModelRepository modelRepository;
    private final MotorcycleRepository motorcycleRepository;
    private final MotorcycleModelMapper mapper;

    public MotorcycleModelService(MotorcycleModelRepository modelRepository,
                                  MotorcycleRepository motorcycleRepository,
                                  MotorcycleModelMapper mapper) {
        this.modelRepository = modelRepository;
        this.motorcycleRepository = motorcycleRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public MotorcycleModelResponse findById(Long id) {
        return mapper.toResponse(getModelById(id));
    }

    @Transactional(readOnly = true)
    public Page<MotorcycleModelResponse> findAll(Pageable pageable) {
        return modelRepository.findAll(pageable).map(mapper::toResponse);
    }

    @Transactional
    public MotorcycleModelResponse create(MotorcycleModelRequest request) {
        if (modelRepository.existsByBrandAndName(request.brand(), request.name())) {
            throw new ConflictException(
                    "Motorcycle model " + request.brand() + " " + request.name() + " already exists");
        }
        MotorcycleModel saved = modelRepository.save(mapper.toEntity(request));
        return mapper.toResponse(saved);
    }

    @Transactional
    public MotorcycleModelResponse update(Long id, MotorcycleModelRequest request) {
        MotorcycleModel model = getModelById(id);
        if (modelRepository.existsByBrandAndNameAndIdNot(request.brand(), request.name(), id)) {
            throw new ConflictException(
                    "Motorcycle model " + request.brand() + " " + request.name() + " already exists");
        }
        mapper.updateEntity(model, request);
        return mapper.toResponse(modelRepository.save(model));
    }

    @Transactional
    public void delete(Long id) {
        MotorcycleModel model = getModelById(id);
        if (motorcycleRepository.existsByModelId(id)) {
            throw new ConflictException(
                    "Motorcycle model " + model.getBrand() + " " + model.getName() + " cannot be deleted because it has motorcycles");
        }
        modelRepository.delete(model);
    }

    private MotorcycleModel getModelById(Long id) {
        return modelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Motorcycle model with id " + id + " not found"));
    }
}
