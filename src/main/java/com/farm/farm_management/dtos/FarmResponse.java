package com.farm.farm_management.dtos;

import java.util.UUID;

public class FarmResponse {

    private UUID id;
    private String farmCity;
    private String farmName;
    private Double farmLatitude;
    private Double farmLongitude;
    private Double farmSurface;

    // Default constructor
    public FarmResponse() {
    }

    // All-args constructor
    public FarmResponse(UUID id, String farmCity, String farmName, Double farmLatitude, Double farmLongitude, Double farmSurface) {
        this.id = id;
        this.farmCity = farmCity;
        this.farmName = farmName;
        this.farmLatitude = farmLatitude;
        this.farmLongitude = farmLongitude;
        this.farmSurface = farmSurface;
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

    public String getFarmCity() {
        return farmCity;
    }

    public void setFarmCity(String farmCity) {
        this.farmCity = farmCity;
    }

    public String getFarmName() {
        return farmName;
    }

    public void setFarmName(String farmName) {
        this.farmName = farmName;
    }

    public Double getFarmLatitude() {
        return farmLatitude;
    }

    public void setFarmLatitude(Double farmLatitude) {
        this.farmLatitude = farmLatitude;
    }

    public Double getFarmLongitude() {
        return farmLongitude;
    }

    public void setFarmLongitude(Double farmLongitude) {
        this.farmLongitude = farmLongitude;
    }

    public Double getFarmSurface() {
        return farmSurface;
    }

    public void setFarmSurface(Double farmSurface) {
        this.farmSurface = farmSurface;
    }

    // toString method
    @Override
    public String toString() {
        return "FarmResponse{" +
                "id=" + id +
                ", farmCity='" + farmCity + '\'' +
                ", farmName='" + farmName + '\'' +
                ", farmLatitude=" + farmLatitude +
                ", farmLongitude=" + farmLongitude +
                ", farmSurface=" + farmSurface +
                '}';
    }

    // Builder class
    public static class Builder {
        private UUID id;
        private String farmCity;
        private String farmName;
        private Double farmLatitude;
        private Double farmLongitude;
        private Double farmSurface;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder farmCity(String farmCity) {
            this.farmCity = farmCity;
            return this;
        }

        public Builder farmName(String farmName) {
            this.farmName = farmName;
            return this;
        }

        public Builder farmLatitude(Double farmLatitude) {
            this.farmLatitude = farmLatitude;
            return this;
        }

        public Builder farmLongitude(Double farmLongitude) {
            this.farmLongitude = farmLongitude;
            return this;
        }

        public Builder farmSurface(Double farmSurface) {
            this.farmSurface = farmSurface;
            return this;
        }

        public FarmResponse build() {
            return new FarmResponse(id, farmCity, farmName, farmLatitude, farmLongitude, farmSurface);
        }
    }
}