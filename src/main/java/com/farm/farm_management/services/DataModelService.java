package com.farm.farm_management.services;

import com.farm.farm_management.dtos.*;
import com.farm.farm_management.exceptions.UserNotFoundException;
import com.farm.farm_management.models.DataModel;
import com.farm.farm_management.models.Farm;
import com.farm.farm_management.models.Node;
import com.farm.farm_management.repositories.DataModelRepository;
import com.farm.farm_management.repositories.NodeRepository;
import jakarta.transaction.Transactional;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Builder
public class DataModelService {

    private final DataModelRepository dataModelRepository;

    @Autowired
    public DataModelService(DataModelRepository dataModelRepository) {
        this.dataModelRepository = dataModelRepository;
    }

    public DataModel addDataModel(DataModelRequest dataModelRequest) {
        DataModel dataModel = mapToDataModel(dataModelRequest);
        return dataModelRepository.save(dataModel);
    }

    public DataModel mapToDataModel(DataModelRequest dataModelRequest) {
        return DataModel.builder()
                .id(dataModelRequest.getId())
                .date(dataModelRequest.getDate())
                .value(dataModelRequest.getValue())
                .build();
    }

    public List<DataModelResponse> getAllDataModels() {
        List<DataModel> dataModels = dataModelRepository.findAll();
        return dataModels.stream().map(this::mapToDataModelResponse).toList();
    }

    public DataModelResponse mapToDataModelResponse(DataModel dataModel) {
        return DataModelResponse.builder()
                .id(dataModel.getId())
                .date(dataModel.getDate())
                .value(dataModel.getValue())
                .build();
    }

    @Transactional
    public DataModel updateDataModel(UUID id, DataModel updatedDataModel) {
        DataModel existingDataModel = dataModelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("DataModel with ID " + id + " not found"));

        existingDataModel.setDate(updatedDataModel.getDate());
        existingDataModel.setValue(updatedDataModel.getValue());

        return dataModelRepository.save(existingDataModel);
    }



    public DataModelResponse getDataModelById(UUID id) {
        DataModel dataModel = dataModelRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("DataModel with ID " + id + " not found"));
        return mapToDataModelResponse(dataModel);
    }



    @Transactional
    public void deleteDataModel(UUID id) {
        if (!dataModelRepository.existsById(id)) {
            throw new UserNotFoundException("DataModel with ID " + id + " not found");
        }
        dataModelRepository.deleteById(id);
    }


    //Get DataModels By Sensor Id
    public List<DataModelResponse> getDataModelBySensorId(UUID sensorId) {
        List<DataModel> dataModels = dataModelRepository.findBySensorId(sensorId);
        return dataModels.stream().map(this::mapToDataModelResponse).toList();
    }



}
