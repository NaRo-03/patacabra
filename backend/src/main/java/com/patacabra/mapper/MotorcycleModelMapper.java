package com.patacabra.mapper;

import com.patacabra.dto.MotorcycleModelRequest;
import com.patacabra.dto.MotorcycleModelResponse;
import com.patacabra.model.MotorcycleModel;
import org.springframework.stereotype.Component;

@Component
public class MotorcycleModelMapper {

    public MotorcycleModel toEntity(MotorcycleModelRequest request) {
        return new MotorcycleModel(
                request.brand(),
                request.name(),
                request.displacement(),
                request.type(),
                request.recommendedPrice()
        );
    }

    public MotorcycleModelResponse toResponse(MotorcycleModel model) {
        return new MotorcycleModelResponse(
                model.getId(),
                model.getBrand(),
                model.getName(),
                model.getDisplacement(),
                model.getType(),
                model.getRecommendedPrice()
        );
    }
    // Copies the request onto an existing entity, so JPA updates it instead of inserting a new one
    public void updateEntity(MotorcycleModel model, MotorcycleModelRequest request) {
        model.setBrand(request.brand());
        model.setName(request.name());
        model.setDisplacement(request.displacement());
        model.setType(request.type());
        model.setRecommendedPrice(request.recommendedPrice());
    }
}
