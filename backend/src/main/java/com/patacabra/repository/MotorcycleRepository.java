package com.patacabra.repository;

import com.patacabra.model.Motorcycle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MotorcycleRepository extends JpaRepository<Motorcycle, Long> {

    boolean existsByModelId(Long modelId);
}
