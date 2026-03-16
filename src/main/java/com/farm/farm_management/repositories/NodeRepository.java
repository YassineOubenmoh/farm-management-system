package com.farm.farm_management.repositories;

import com.farm.farm_management.models.Farm;
import com.farm.farm_management.models.Node;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface NodeRepository extends JpaRepository<Node, UUID> {

    Optional<Node> findById(UUID id);

    List<Node> findByFarmId(UUID farmId);
}
