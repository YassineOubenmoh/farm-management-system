package com.farm.farm_management.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class DataModel {

    @Id
    @GeneratedValue
    private UUID id;

    private LocalDateTime date;
    private Double value;

    @ManyToOne
    @JsonBackReference("sensor_data")
    @JoinColumn(name = "id_sensor")
    private Sensor sensor;

    // Default constructor
    public DataModel() {
    }

    // All-args constructor
    public DataModel(UUID id, LocalDateTime date, Double value, Sensor sensor) {
        this.id = id;
        this.date = date;
        this.value = value;
        this.sensor = sensor;
    }

    // Builder static method
    public static Builder builder() {
        return new Builder();
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public Sensor getSensor() {
        return sensor;
    }

    public void setSensor(Sensor sensor) {
        this.sensor = sensor;
    }

    // toString method
    @Override
    public String toString() {
        return "DataModel{" +
                "id=" + id +
                ", date=" + date +
                ", value=" + value +
                ", sensor=" + (sensor != null ? sensor.getId() : null) +
                '}';
    }

    // Builder class
    public static class Builder {
        private UUID id;
        private LocalDateTime date;
        private Double value;
        private Sensor sensor;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder date(LocalDateTime date) {
            this.date = date;
            return this;
        }

        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        public Builder sensor(Sensor sensor) {
            this.sensor = sensor;
            return this;
        }

        public DataModel build() {
            return new DataModel(id, date, value, sensor);
        }
    }
}