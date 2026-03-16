package com.farm.farm_management.repositories;

import com.farm.farm_management.models.DataModel;
import com.farm.farm_management.models.Farm;
import com.farm.farm_management.models.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SensorRepository extends JpaRepository<Sensor, UUID> {

    Optional<Sensor> findById(UUID id);

    List<Sensor> findByNodeId(UUID nodeId);

    List<Sensor> findByAdminId(UUID adminId);




}
