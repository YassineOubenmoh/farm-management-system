package com.farm.farm_management.dtos;

import java.util.UUID;

public class NodeResponse {

    private UUID id;
    private String nodeName;

    // Default constructor
    public NodeResponse() {
    }

    // All-args constructor
    public NodeResponse(UUID id, String nodeName) {
        this.id = id;
        this.nodeName = nodeName;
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

    // toString method
    @Override
    public String toString() {
        return "NodeResponse{" +
                "id=" + id +
                ", nodeName='" + nodeName + '\'' +
                '}';
    }

    // Builder class
    public static class Builder {
        private UUID id;
        private String nodeName;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder nodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }

        public NodeResponse build() {
            return new NodeResponse(id, nodeName);
        }
    }
}