package com.farm.farm_management.controllers;

import com.farm.farm_management.dtos.FarmRequest;
import com.farm.farm_management.dtos.FarmResponse;
import com.farm.farm_management.exceptions.UserNotFoundException;
import com.farm.farm_management.models.Farm;
import com.farm.farm_management.repositories.FarmRepository;
import com.farm.farm_management.services.FarmService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/farm")
public class FarmController {

    private static final Logger logger = LoggerFactory.getLogger(FarmController.class);

    private final FarmService farmService;
    public FarmController(FarmService farmService) {
        this.farmService = farmService;
    }


    @GetMapping("/find/{id}")
    public ResponseEntity<FarmResponse> getFarmById(@PathVariable UUID id) {
        try {
            FarmResponse farmResponse = farmService.getFarmById(id);
            return new ResponseEntity<>(farmResponse, HttpStatus.OK);
        } catch (UserNotFoundException e) {
            logger.error("Error fetching farm by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Unexpected error fetching farm by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @GetMapping("/all")
    public ResponseEntity<List<FarmResponse>> getAllFarms() {
        List<FarmResponse> farmResponses = farmService.getAllFarms();
        return new ResponseEntity<>(farmResponses, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Farm> addFarm(@RequestBody FarmRequest farmRequest) {
        Farm newFarm = farmService.addFarm(farmRequest);
        return new ResponseEntity<>(newFarm, HttpStatus.CREATED);
    }



    @PutMapping("/update/{id}")
    public ResponseEntity<Farm> updateFarm(@PathVariable UUID id, @RequestBody Farm farm) {
        Farm farmUpdated = farmService.updateFarm(id, farm);
        return new ResponseEntity<>(farmUpdated, HttpStatus.OK);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteFarm(@PathVariable UUID id) {
        try {
            farmService.deleteFarm(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (UserNotFoundException e) {
            logger.error("Error deleting farm by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Unexpected error deleting farm by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }



    // Get Farms By Manager ID
    @GetMapping("/manager/{managerId}")
    public ResponseEntity<List<FarmResponse>> getFarmsByManagerId(@PathVariable UUID managerId) {
        try {
            List<FarmResponse> farmResponses = farmService.getFarmsByManagerId(managerId);
            return new ResponseEntity<>(farmResponses, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error fetching farms by manager ID: {}", managerId, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get Farms By Admin ID
    @GetMapping("/admin/{adminId}")
    public ResponseEntity<List<FarmResponse>> getFarmsByAdminId(@PathVariable UUID adminId) {
        try {
            List<FarmResponse> farmResponses = farmService.getFarmsByAdminId(adminId);
            return new ResponseEntity<>(farmResponses, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error fetching farms by admin ID: {}", adminId, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
