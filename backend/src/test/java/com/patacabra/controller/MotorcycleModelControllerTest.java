package com.patacabra.controller;

import com.patacabra.dto.MotorcycleModelResponse;
import com.patacabra.exception.ConflictException;
import com.patacabra.exception.ResourceNotFoundException;
import com.patacabra.model.MotorcycleType;
import com.patacabra.service.MotorcycleModelService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MotorcycleModelController.class)
class MotorcycleModelControllerTest {

    @Autowired // Field injection is acceptable in tests, this class is only instantiated by JUnit
    private MockMvc mockMvc;

    @MockitoBean
    private MotorcycleModelService service;

    private MotorcycleModelResponse response() {
        return new MotorcycleModelResponse(1L, "Yamaha", "MT-07", 689, MotorcycleType.NAKED, new BigDecimal("7999.00"));
    }

    private static final String VALID_JSON = """
            {
            "brand": "Yamaha",
            "name": "MT-07",
            "displacement": 689,
            "type": "NAKED",
            "recommendedPrice": 7999.00
            }
            """;

    // TESTS FOR FIND BY ID
    @Test
    void findByIdReturns200WithModel() throws Exception {
        when(service.findById(1L)).thenReturn(response());

        mockMvc.perform(get("/api/models/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.brand").value("Yamaha"));
    }
    @Test
    void findByIdReturns404WhenModelDoesNotExist() throws Exception {
        when(service.findById(99L)).thenThrow(new ResourceNotFoundException("Motorcycle model with id 99 not found"));

        mockMvc.perform(get("/api/models/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("Motorcycle model with id 99 not found"));
    }

    // TESTS FOR CREATE
    @Test
    void createReturns201WithCreatedModel() throws Exception {
        when(service.create(any())).thenReturn(response());

        mockMvc.perform(post("/api/models")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.brand").value("Yamaha"));
    }
    @Test
    void createReturns400WhenRequestIsInvalid() throws Exception {
        String invalidJson = """
                {
                "brand": "",
                "name": "MT-07",
                "displacement": 689,
                "type": "NAKED",
                "recommendedPrice": -5000.00
                }
                """;

        mockMvc.perform(post("/api/models")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.brand").exists())
                .andExpect(jsonPath("$.errors.recommendedPrice").exists());
        verify (service, never()).create(any());
    }
    @Test
    void createReturns409WhenModelAlreadyExists() throws Exception {
        when(service.create(any())).thenThrow(new ConflictException("Motorcycle model Yamaha MT-07 already exists"));

        mockMvc.perform(post("/api/models")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_JSON))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.detail").value("Motorcycle model Yamaha MT-07 already exists"));
    }

    //TESTS FOR UPDATE
    @Test
    void updateReturns200WithUpdatedModel() throws Exception {
        when(service.update(eq(1L), any())).thenReturn(response());

        mockMvc.perform(put("/api/models/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }
    @Test
    void updateReturns404WhenModelDoesNotExist() throws Exception {
        when(service.update(eq(99L), any())).thenThrow(new ResourceNotFoundException("Motorcycle model with id 99 not found"));

        mockMvc.perform(put("/api/models/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("Motorcycle model with id 99 not found"));
    }

    //TESTS FOR DELETE
    @Test
    void deleteReturns204WhenModelIsDeleted() throws Exception {
        mockMvc.perform(delete("/api/models/1"))
                .andExpect(status().isNoContent());
        verify(service).delete(1L);
    }
    @Test
    void deleteReturns409WhenModelHasMotorcycles() throws Exception {
        doThrow(new ConflictException("Motorcycle model Yamaha MT-07 cannot be deleted because it has motorcycles"))
                .when(service).delete(1L);
        mockMvc.perform(delete("/api/models/1"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.detail").value("Motorcycle model Yamaha MT-07 cannot be deleted because it has motorcycles"));
    }
}
