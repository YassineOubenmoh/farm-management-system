package com.farm.farm_management.repositories;

import com.farm.farm_management.models.Farm;
import com.farm.farm_management.models.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FarmRepository extends JpaRepository<Farm, UUID> {

    Optional<Farm> findById(UUID id);

    List<Farm> findByManagerId(UUID managerId);

    List<Farm> findByAdminId(UUID adminId);
}
