package com.farm.farm_management.controllers;

import com.farm.farm_management.dtos.*;
import com.farm.farm_management.exceptions.UserNotFoundException;
import com.farm.farm_management.models.DataModel;
import com.farm.farm_management.models.Sensor;
import com.farm.farm_management.services.DataModelService;
import com.farm.farm_management.services.SensorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/sensor")
public class SensorController {

    private static final Logger logger = LoggerFactory.getLogger(SensorController.class);

    private final SensorService sensorService;
    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }


    @GetMapping("/find/{id}")
    public ResponseEntity<SensorResponse> getSensorById(@PathVariable UUID id) {
        try {
            SensorResponse sensorResponse = sensorService.getSensorById(id);
            return new ResponseEntity<>(sensorResponse, HttpStatus.OK);
        } catch (UserNotFoundException e) {
            logger.error("Error fetching sensor by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Unexpected error fetching sensor by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @GetMapping("/all")
    public ResponseEntity<List<SensorResponse>> getAllSensors() {
        List<SensorResponse> sensorResponses = sensorService.getAllSensors();
        return new ResponseEntity<>(sensorResponses, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Sensor> addSensor(@RequestBody SensorRequest sensorRequest) {
        Sensor newSensor = sensorService.addSensor(sensorRequest);
        return new ResponseEntity<>(newSensor, HttpStatus.CREATED);
    }



    @PutMapping("/update/{id}")
    public ResponseEntity<Sensor> updateSensor(@PathVariable UUID id, @RequestBody Sensor sensor) {
        Sensor sensorUpdated = sensorService.updateSensor(id, sensor);
        return new ResponseEntity<>(sensorUpdated, HttpStatus.OK);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSensor(@PathVariable UUID id) {
        try {
            sensorService.deleteSensor(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (UserNotFoundException e) {
            logger.error("Error deleting sensor by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Unexpected error deleting sensor by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }



    // Get Sensors By Node ID
    @GetMapping("/node/{nodeId}")
    public ResponseEntity<List<SensorResponse>> getSensorsByNodeId(@PathVariable UUID nodeId) {
        try {
            List<SensorResponse> sensorResponses = sensorService.getSensorsByNodeId(nodeId);
            return new ResponseEntity<>(sensorResponses, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error fetching sensors by node ID: {}", nodeId, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get Sensors By Admin ID
    @GetMapping("/admin/{adminId}")
    public ResponseEntity<List<SensorResponse>> getSensorsByAdminId(@PathVariable UUID adminId) {
        try {
            List<SensorResponse> sensorResponses = sensorService.getSensorsByAdminId(adminId);
            return new ResponseEntity<>(sensorResponses, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error fetching sensors by admin ID: {}", adminId, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
