package com.farm.farm_management.controllers;

import com.farm.farm_management.dtos.DataModelRequest;
import com.farm.farm_management.dtos.DataModelResponse;
import com.farm.farm_management.dtos.NodeRequest;
import com.farm.farm_management.dtos.NodeResponse;
import com.farm.farm_management.exceptions.UserNotFoundException;
import com.farm.farm_management.models.DataModel;
import com.farm.farm_management.models.Node;
import com.farm.farm_management.services.DataModelService;
import com.farm.farm_management.services.NodeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/data")
public class DataModelController {

    private static final Logger logger = LoggerFactory.getLogger(DataModelController.class);

    private final DataModelService dataModelService;
    public DataModelController(DataModelService dataModelService) {
        this.dataModelService = dataModelService;
    }


    @GetMapping("/find/{id}")
    public ResponseEntity<DataModelResponse> getDataModelById(@PathVariable UUID id) {
        try {
            DataModelResponse dataModelResponse = dataModelService.getDataModelById(id);
            return new ResponseEntity<>(dataModelResponse, HttpStatus.OK);
        } catch (UserNotFoundException e) {
            logger.error("Error fetching dataModel by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Unexpected error fetching dataModel by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @GetMapping("/all")
    public ResponseEntity<List<DataModelResponse>> getAllDataModels() {
        List<DataModelResponse> dataModelResponses = dataModelService.getAllDataModels();
        return new ResponseEntity<>(dataModelResponses, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<DataModel> addDataModel(@RequestBody DataModelRequest dataModelRequest) {
        DataModel newDataModel = dataModelService.addDataModel(dataModelRequest);
        return new ResponseEntity<>(newDataModel, HttpStatus.CREATED);
    }



    @PutMapping("/update/{id}")
    public ResponseEntity<DataModel> updateDataModel(@PathVariable UUID id, @RequestBody DataModel dataModel) {
        DataModel dataModelUpdated = dataModelService.updateDataModel(id, dataModel);
        return new ResponseEntity<>(dataModelUpdated, HttpStatus.OK);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteDataModel(@PathVariable UUID id) {
        try {
            dataModelService.deleteDataModel(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (UserNotFoundException e) {
            logger.error("Error deleting dataModel by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Unexpected error deleting dataModel by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }



    // Get DataModels By Sensor ID
    @GetMapping("/sensor/{sensorId}")
    public ResponseEntity<List<DataModelResponse>> getDataModelBySensorId(@PathVariable UUID sensorId) {
        try {
            List<DataModelResponse> dataModelResponses = dataModelService.getDataModelBySensorId(sensorId);
            return new ResponseEntity<>(dataModelResponses, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error fetching data models by sensor ID: {}", sensorId, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
