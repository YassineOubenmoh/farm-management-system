package com.farm.farm_management.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
public class Node {

    @Id
    @GeneratedValue
    private UUID id;
    private String nodeName;

    @ManyToOne
    @JsonBackReference("farm_node")
    @JoinColumn(name = "id_farm")
    private Farm farm;

    @ManyToOne
    @JsonBackReference("admin_node")
    @JoinColumn(name = "id_admin")
    private Admin admin; // Corrected field name

    @JsonManagedReference("node_sensor")
    @OneToMany(mappedBy = "node")
    private List<Sensor> sensors;

    // Default constructor
    public Node() {
    }

    // All-args constructor
    public Node(UUID id, String nodeName, Farm farm, Admin admin, List<Sensor> sensors) {
        this.id = id;
        this.nodeName = nodeName;
        this.farm = farm;
        this.admin = admin; // Corrected field name
        this.sensors = sensors;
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

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public Farm getFarm() {
        return farm;
    }

    public void setFarm(Farm farm) {
        this.farm = farm;
    }

    public Admin getAdmin() { // Corrected getter name
        return admin;
    }

    public void setAdmin(Admin admin) { // Corrected setter name
        this.admin = admin;
    }

    public List<Sensor> getSensors() {
        return sensors;
    }

    public void setSensors(List<Sensor> sensors) {
        this.sensors = sensors;
    }

    // toString method
    @Override
    public String toString() {
        return "Node{" +
                "id=" + id +
                ", nodeName='" + nodeName + '\'' +
                ", farm=" + (farm != null ? farm.getId() : null) +
                ", admin=" + (admin != null ? admin.getId() : null) + // Corrected field name
                ", sensors=" + (sensors != null ? sensors.size() : 0) +
                '}';
    }

    // Builder class
    public static class Builder {
        private UUID id;
        private String nodeName;
        private Farm farm;
        private Admin admin; // Corrected field name
        private List<Sensor> sensors;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder nodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }

        public Builder farm(Farm farm) {
            this.farm = farm;
            return this;
        }

        public Builder admin(Admin admin) { // Corrected field name
            this.admin = admin;
            return this;
        }

        public Builder sensors(List<Sensor> sensors) {
            this.sensors = sensors;
            return this;
        }

        public Node build() {
            return new Node(id, nodeName, farm, admin, sensors); // Corrected field name
        }
    }
}