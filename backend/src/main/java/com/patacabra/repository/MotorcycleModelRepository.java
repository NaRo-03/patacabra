package com.patacabra.repository;

import com.patacabra.model.MotorcycleModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MotorcycleModelRepository extends JpaRepository<MotorcycleModel, Long> {

    boolean existsMotorcycleModelByBrandAndName(String brand, String name);

    boolean existsMotorcycleModelByBrandAndNameAndIdNot(String brand, String name, Long id);
}
