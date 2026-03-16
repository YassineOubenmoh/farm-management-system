package com.farm.farm_management.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
public class Farm {

    @Id
    @GeneratedValue
    private UUID id;
    private String farmCity;
    private String farmName;
    private Double farmLatitude;
    private Double farmLongitude;
    private Double farmSurface;

    @ManyToOne
    @JsonBackReference("manager_farm")
    @JoinColumn(name = "id_manager")
    private Manager manager;

    @JsonManagedReference("farm_node")
    @OneToMany(mappedBy = "farm")
    private List<Node> nodes;

    @ManyToOne
    @JsonBackReference("admin_farm")
    @JoinColumn(name = "id_admin")
    private Admin admin; // Corrected field name

    // Default constructor
    public Farm() {
    }

    // All-args constructor
    public Farm(UUID id, String farmCity, String farmName, Double farmLatitude, Double farmLongitude, Double farmSurface, Manager manager, List<Node> nodes, Admin admin) {
        this.id = id;
        this.farmCity = farmCity;
        this.farmName = farmName;
        this.farmLatitude = farmLatitude;
        this.farmLongitude = farmLongitude;
        this.farmSurface = farmSurface;
        this.manager = manager;
        this.nodes = nodes;
        this.admin = admin; // Corrected field name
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

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public List<Node> getNodes() {
        return nodes;
    }

    public void setNodes(List<Node> nodes) {
        this.nodes = nodes;
    }

    public Admin getAdmin() { // Corrected getter name
        return admin;
    }

    public void setAdmin(Admin admin) { // Corrected setter name
        this.admin = admin;
    }

    // toString method
    @Override
    public String toString() {
        return "Farm{" +
                "id=" + id +
                ", farmCity='" + farmCity + '\'' +
                ", farmName='" + farmName + '\'' +
                ", farmLatitude=" + farmLatitude +
                ", farmLongitude=" + farmLongitude +
                ", farmSurface=" + farmSurface +
                ", manager=" + (manager != null ? manager.getId() : null) +
                ", nodes=" + (nodes != null ? nodes.size() : 0) +
                ", admin=" + (admin != null ? admin.getId() : null) + // Corrected field name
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
        private Manager manager;
        private List<Node> nodes;
        private Admin admin; // Corrected field name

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

        public Builder manager(Manager manager) {
            this.manager = manager;
            return this;
        }

        public Builder nodes(List<Node> nodes) {
            this.nodes = nodes;
            return this;
        }

        public Builder admin(Admin admin) { // Corrected field name
            this.admin = admin;
            return this;
        }

        public Farm build() {
            return new Farm(id, farmCity, farmName, farmLatitude, farmLongitude, farmSurface, manager, nodes, admin); // Corrected field name
        }
    }
}