package com.farm.farm_management.services;

import com.farm.farm_management.dtos.NodeRequest;
import com.farm.farm_management.dtos.NodeResponse;
import com.farm.farm_management.dtos.SensorRequest;
import com.farm.farm_management.dtos.SensorResponse;
import com.farm.farm_management.exceptions.UserNotFoundException;
import com.farm.farm_management.models.Node;
import com.farm.farm_management.models.Sensor;
import com.farm.farm_management.repositories.NodeRepository;
import com.farm.farm_management.repositories.SensorRepository;
import jakarta.transaction.Transactional;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Builder
public class SensorService {

    private final SensorRepository sensorRepository;

    @Autowired
    public SensorService(SensorRepository sensorRepository) {
        this.sensorRepository = sensorRepository;
    }

    public Sensor addSensor(SensorRequest sensorRequest) {
        Sensor sensor = mapToSensor(sensorRequest);
        return sensorRepository.save(sensor);
    }

    public Sensor mapToSensor(SensorRequest sensorRequest) {
        return Sensor.builder()
                .type(sensorRequest.getType())
                .visibility(sensorRequest.getVisibility())
                .build();
    }

    public List<SensorResponse> getAllSensors() {
        List<Sensor> sensors = sensorRepository.findAll();
        return sensors.stream().map(this::mapToSensorResponse).toList();
    }

    public SensorResponse mapToSensorResponse(Sensor sensor) {
        return SensorResponse.builder()
                .id(sensor.getId())
                .type(sensor.getType())
                .visibility(sensor.getVisibility())
                .build();
    }

    @Transactional
    public Sensor updateSensor(UUID id, Sensor updatedSensor) {
        Sensor existingSensor = sensorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Sensor with ID " + id + " not found"));

        existingSensor.setType(updatedSensor.getType());
        existingSensor.setVisibility(updatedSensor.getVisibility());

        return sensorRepository.save(existingSensor);
    }

    public SensorResponse getSensorById(UUID id) {
        Sensor sensor = sensorRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Sensor with ID " + id + " not found"));
        return mapToSensorResponse(sensor);
    }

    @Transactional
    public void deleteSensor(UUID id) {
        if (!sensorRepository.existsById(id)) {
            throw new UserNotFoundException("Sensor with ID " + id + " not found");
        }
        sensorRepository.deleteById(id);
    }



    //Get Sensors By Node Id
    public List<SensorResponse> getSensorsByNodeId(UUID nodeId) {
        List<Sensor> sensors = sensorRepository.findByNodeId(nodeId);
        return sensors.stream().map(this::mapToSensorResponse).toList();
    }


    //Get Sensors By Admin Id
    public List<SensorResponse> getSensorsByAdminId(UUID adminId) {
        List<Sensor> sensors = sensorRepository.findByAdminId(adminId);
        return sensors.stream().map(this::mapToSensorResponse).toList();
    }
}
