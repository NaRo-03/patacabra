package com.patacabra.repository;

import com.patacabra.model.MotorcycleModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MotorcycleModelRepository extends JpaRepository<MotorcycleModel, Long> {

    boolean existsByBrandAndName(String brand, String name);

    boolean existsByBrandAndNameAndIdNot(String brand, String name, Long id);
}
