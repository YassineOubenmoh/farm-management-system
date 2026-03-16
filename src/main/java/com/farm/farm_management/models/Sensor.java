package com.farm.farm_management.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
public class Sensor {

    @Id
    @GeneratedValue
    private UUID id;
    private String type;
    private Boolean visibility;

    @ManyToOne
    @JsonBackReference("admin_sensor")
    @JoinColumn(name = "id_admin")
    private Admin admin; // Corrected field name

    @ManyToOne
    @JsonBackReference("node_sensor")
    @JoinColumn(name = "id_node")
    private Node node;

    @JsonManagedReference("sensor_data")
    @OneToMany(mappedBy = "sensor")
    private List<DataModel> dataList;

    // Default constructor
    public Sensor() {
    }

    // All-args constructor
    public Sensor(UUID id, String type, Boolean visibility, Admin admin, Node node, List<DataModel> dataList) {
        this.id = id;
        this.type = type;
        this.visibility = visibility;
        this.admin = admin; // Corrected field name
        this.node = node;
        this.dataList = dataList;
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

    public Admin getAdmin() { // Corrected getter name
        return admin;
    }

    public void setAdmin(Admin admin) { // Corrected setter name
        this.admin = admin;
    }

    public Node getNode() {
        return node;
    }

    public void setNode(Node node) {
        this.node = node;
    }

    public List<DataModel> getDataList() {
        return dataList;
    }

    public void setDataList(List<DataModel> dataList) {
        this.dataList = dataList;
    }

    // toString method
    @Override
    public String toString() {
        return "Sensor{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", visibility=" + visibility +
                ", admin=" + (admin != null ? admin.getId() : null) + // Corrected field name
                ", node=" + (node != null ? node.getId() : null) +
                ", dataList=" + (dataList != null ? dataList.size() : 0) +
                '}';
    }

    // Builder class
    public static class Builder {
        private UUID id;
        private String type;
        private Boolean visibility;
        private Admin admin; // Corrected field name
        private Node node;
        private List<DataModel> dataList;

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

        public Builder admin(Admin admin) { // Corrected field name
            this.admin = admin;
            return this;
        }

        public Builder node(Node node) {
            this.node = node;
            return this;
        }

        public Builder dataList(List<DataModel> dataList) {
            this.dataList = dataList;
            return this;
        }

        public Sensor build() {
            return new Sensor(id, type, visibility, admin, node, dataList); // Corrected field name
        }
    }
}