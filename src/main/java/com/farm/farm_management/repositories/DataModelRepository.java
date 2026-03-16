package com.farm.farm_management.repositories;

import com.farm.farm_management.models.DataModel;
import com.farm.farm_management.models.Farm;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DataModelRepository extends JpaRepository<DataModel, UUID> {

    Optional<DataModel> findById(UUID id);

    List<DataModel> findBySensorId(UUID sensorId);
}
