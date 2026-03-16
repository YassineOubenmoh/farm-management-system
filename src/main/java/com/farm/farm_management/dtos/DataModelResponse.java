package com.farm.farm_management.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public class DataModelResponse {

    private UUID id;
    private LocalDateTime date;
    private Double value;

    // Default constructor
    public DataModelResponse() {
    }

    // All-args constructor
    public DataModelResponse(UUID id, LocalDateTime date, Double value) {
        this.id = id;
        this.date = date;
        this.value = value;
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

    // toString method
    @Override
    public String toString() {
        return "DataModelResponse{" +
                "id=" + id +
                ", date=" + date +
                ", value=" + value +
                '}';
    }

    // Builder class
    public static class Builder {
        private UUID id;
        private LocalDateTime date;
        private Double value;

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

        public DataModelResponse build() {
            return new DataModelResponse(id, date, value);
        }
    }
}