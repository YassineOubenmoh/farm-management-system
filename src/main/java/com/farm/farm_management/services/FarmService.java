package com.farm.farm_management.services;

import com.farm.farm_management.dtos.FarmRequest;
import com.farm.farm_management.dtos.FarmResponse;
import com.farm.farm_management.exceptions.UserNotFoundException;
import com.farm.farm_management.models.Farm;
import com.farm.farm_management.repositories.FarmRepository;
import jakarta.transaction.Transactional;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Builder
public class FarmService {

    private final FarmRepository farmRepository;

    @Autowired
    public FarmService(FarmRepository farmRepository) {
        this.farmRepository = farmRepository;
    }

    public Farm addFarm(FarmRequest farmRequest) {
        Farm farm = mapToFarm(farmRequest);
        return farmRepository.save(farm);
    }

    public Farm mapToFarm(FarmRequest farmRequest) {
        return Farm.builder()
                .id(farmRequest.getId())
                .farmCity(farmRequest.getFarmCity())
                .farmName(farmRequest.getFarmName())
                .farmLatitude(farmRequest.getFarmLatitude())
                .farmLongitude(farmRequest.getFarmLongitude())
                .farmSurface(farmRequest.getFarmSurface())
                .build();
    }

    public List<FarmResponse> getAllFarms() {
        List<Farm> farms = farmRepository.findAll();
        return farms.stream().map(this::mapToFarmResponse).toList();
    }

    public FarmResponse mapToFarmResponse(Farm farm) {
        return FarmResponse.builder()
                .id(farm.getId())
                .farmCity(farm.getFarmCity())
                .farmName(farm.getFarmName())
                .farmLatitude(farm.getFarmLatitude())
                .farmLongitude(farm.getFarmLongitude())
                .farmSurface(farm.getFarmSurface())
                .build();
    }

    @Transactional
    public Farm updateFarm(UUID id, Farm updatedFarm) {
        Farm existingFarm = farmRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Farm with ID " + id + " not found"));

        existingFarm.setFarmName(updatedFarm.getFarmName());
        existingFarm.setFarmCity(updatedFarm.getFarmCity());
        existingFarm.setFarmLatitude(updatedFarm.getFarmLatitude());
        existingFarm.setFarmLongitude(updatedFarm.getFarmLongitude());
        existingFarm.setFarmSurface(updatedFarm.getFarmSurface());

        return farmRepository.save(existingFarm);
    }

    public FarmResponse getFarmById(UUID id) {
        Farm farm = farmRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Farm with ID " + id + " not found"));
        return mapToFarmResponse(farm);
    }

    @Transactional
    public void deleteFarm(UUID id) {
        if (!farmRepository.existsById(id)) {
            throw new UserNotFoundException("Farm with ID " + id + " not found");
        }
        farmRepository.deleteById(id);
    }


    //Get Farms By Manager Id
    public List<FarmResponse> getFarmsByManagerId(UUID managerId) {
        List<Farm> farms = farmRepository.findByManagerId(managerId);
        return farms.stream().map(this::mapToFarmResponse).toList();
    }


    //Get Farms By Admin Id
    public List<FarmResponse> getFarmsByAdminId(UUID adminId) {
        List<Farm> farms = farmRepository.findByAdminId(adminId);
        return farms.stream().map(this::mapToFarmResponse).toList();
    }




}