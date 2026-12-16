package com.patacabra.service;

import com.patacabra.dto.MotorcycleModelRequest;
import com.patacabra.dto.MotorcycleModelResponse;
import com.patacabra.exception.ConflictException;
import com.patacabra.exception.ResourceNotFoundException;
import com.patacabra.mapper.MotorcycleModelMapper;
import com.patacabra.model.MotorcycleModel;
import com.patacabra.model.MotorcycleType;
import com.patacabra.repository.MotorcycleModelRepository;
import com.patacabra.repository.MotorcycleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class MotorcycleModelServiceTest {

    @Mock // Mock the repository to isolate the service layer for testing
    private MotorcycleModelRepository modelRepository;

    @Mock
    private MotorcycleRepository motorcycleRepository;

    @Mock
    private MotorcycleModelService service;

    @BeforeEach
        // Initialize the service with mocked dependencies every time before each test
    void setUp() {
        service = new MotorcycleModelService(modelRepository, motorcycleRepository, new MotorcycleModelMapper());
    }

    // Aux methods to create test data
    private MotorcycleModelRequest request() {
        return new MotorcycleModelRequest("Yamaha", "MT-07", 689, MotorcycleType.NAKED, new BigDecimal("7999.00"));
    }

    private MotorcycleModel model(Long id) {
        MotorcycleModel model = new MotorcycleModel("Yamaha", "MT-07", 689, MotorcycleType.NAKED, new BigDecimal("7999.00"));
        model.setId(id);
        return model;
    }

    // TESTS FOR FIND BY ID
    @Test
    void finByIdThrowsNotFoundExceptionWhenModelDoesNotExist() {
        when(modelRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void findByIdReturnsModelWhenItExists() {
        when(modelRepository.findById(1L)).thenReturn(Optional.of(model(1L)));

        MotorcycleModelResponse response = service.findById(1L);

        assertEquals(1L, response.id());
        assertEquals("Yamaha", response.brand());
        assertEquals("MT-07", response.name());
    }

    // TESTS FOR CREATE
    @Test
    void createThrowsConflictWhenModelAlreadyExists() {
        when(modelRepository.existsByBrandAndName("Yamaha", "MT-07")).thenReturn(true);

        assertThrows(ConflictException.class, () -> service.create(request()));
        verify(modelRepository, never()).save(any());
    }

    @Test
    void createSavesModelWhenItDoesNotExist() {
        when(modelRepository.existsByBrandAndName("Yamaha", "MT-07")).thenReturn(false);
        when(modelRepository.save(any(MotorcycleModel.class))).thenReturn(model(1L));

        MotorcycleModelResponse response = service.create(request());

        assertEquals(1L, response.id());
        assertEquals("Yamaha", response.brand());
        verify(modelRepository).save(any(MotorcycleModel.class));
    }

    // TESTS FOR UPDATE
    @Test
    void updateThrowsNotFoundWhenModelDoesNotExist() {
        when(modelRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.update(99L, request()));
        verify(modelRepository, never()).save(any());
    }

    @Test
    void updateThrowsConflictWhenAnotherModelHasSameName() {
        when(modelRepository.findById(1L)).thenReturn(Optional.of(model(1L)));
        when(modelRepository.existsByBrandAndNameAndIdNot("Yamaha", "MT-07", 1L)).thenReturn(true);

        assertThrows(ConflictException.class, () -> service.update(1L, request()));
        verify(modelRepository, never()).save(any());
    }

    @Test
    void updateModifiesModelWhenNameIsAvailable() {
        MotorcycleModel model = model(1L);
        MotorcycleModelRequest request = new MotorcycleModelRequest(
                "Yamaha", "MT-07", 689, MotorcycleType.NAKED, new BigDecimal("8499.00"));
        when(modelRepository.findById(1L)).thenReturn(Optional.of(model));
        when(modelRepository.existsByBrandAndNameAndIdNot("Yamaha", "MT-07", 1L)).thenReturn(false);
        when(modelRepository.save(model)).thenReturn(model);

        MotorcycleModelResponse response = service.update(1L, request);

        assertEquals(1L, response.id());
        assertEquals(new BigDecimal("8499.00"), response.recommendedPrice());
    }

    // TESTS FOR DELETE
    @Test
    void deleteThrowsConflictWhenModelHasMotorcycles() {
        when(modelRepository.findById(1L)).thenReturn(Optional.of(model(1L)));
        when(motorcycleRepository.existsByModelId(1L)).thenReturn(true);

        assertThrows(ConflictException.class, () -> service.delete(1L));
        verify(modelRepository, never()).delete(any());
    }

    @Test
    void deleteRemovesModelWhenItHasNoMotorcycles() {
        MotorcycleModel model = model(1L);
        when(modelRepository.findById(1L)).thenReturn(Optional.of(model));
        when(motorcycleRepository.existsByModelId(1L)).thenReturn(false);

        service.delete(1L);
        verify(modelRepository).delete(model);
    }
}
