package com.farm.farm_management.dtos;

import java.util.UUID;

public class SensorResponse {

    private UUID id;
    private String type;
    private Boolean visibility;

    // Default constructor
    public SensorResponse() {
    }

    // All-args constructor
    public SensorResponse(UUID id, String type, Boolean visibility) {
        this.id = id;
        this.type = type;
        this.visibility = visibility;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Boolean getVisibility() {
        return visibility;
    }

    public void setVisibility(Boolean visibility) {
        this.visibility = visibility;
    }

    // toString method
    @Override
    public String toString() {
        return "SensorResponse{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", visibility=" + visibility +
                '}';
    }

    // Builder class
    public static class Builder {
        private UUID id;
        private String type;
        private Boolean visibility;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public Builder visibility(Boolean visibility) {
            this.visibility = visibility;
            return this;
        }

        public SensorResponse build() {
            return new SensorResponse(id, type, visibility);
        }
    }
}